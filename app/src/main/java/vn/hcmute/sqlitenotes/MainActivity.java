package vn.hcmute.sqlitenotes;

import android.app.AlertDialog;
import android.app.Dialog;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHandler databaseHandler;
    ListView lvListView;
    ArrayList<NotesModel> arrayList;
    NotesAdapter adapter;

    TextView txtCount;
    Button btnAddNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        txtCount = findViewById(R.id.txtCount);
        btnAddNote = findViewById(R.id.btnAddNote);
        lvListView = findViewById(R.id.lvListView);

        // Khởi tạo DB + adapter
        databaseHandler = new DatabaseHandler(this);
        arrayList = new ArrayList<>();
        adapter = new NotesAdapter(this, R.layout.item_note, arrayList);
        lvListView.setAdapter(adapter);

        // Nút thêm notes
        btnAddNote.setOnClickListener(v -> showDialogAdd());

        // Load dữ liệu lần đầu
        loadData();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuAdd) {
            showDialogAdd();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void showDialogAdd() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_note);

        EditText edtName = dialog.findViewById(R.id.edtNameNote);
        Button btnThem = dialog.findViewById(R.id.btnThem);
        Button btnHuy = dialog.findViewById(R.id.btnHuy);

        btnHuy.setOnClickListener(v -> dialog.dismiss());

        btnThem.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Tên không được rỗng",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            databaseHandler.queryData("INSERT INTO " + DatabaseHandler.TABLE_NOTES +
                    " VALUES(null, '" + name + "')");
            loadData();
            dialog.dismiss();
        });

        dialog.show();
    }

    public void showDialogUpdate(int idNote, String oldName) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_update_note);

        EditText edtName = dialog.findViewById(R.id.edtNameUpdate);
        Button btnLuu = dialog.findViewById(R.id.btnLuu);
        Button btnHuy = dialog.findViewById(R.id.btnHuy);

        edtName.setText(oldName);
        edtName.setSelection(edtName.getText().length());

        btnHuy.setOnClickListener(v -> dialog.dismiss());

        btnLuu.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Tên không được rỗng",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            String sql = "UPDATE " + DatabaseHandler.TABLE_NOTES +
                    " SET " + DatabaseHandler.COL_NAME + " = '" + name + "'" +
                    " WHERE " + DatabaseHandler.COL_ID + " = " + idNote;
            databaseHandler.queryData(sql);
            loadData();
            dialog.dismiss();
        });

        dialog.show();
    }

    public void showDialogDelete(int idNote, String nameNote) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_delete_note);

        TextView txtMessage = dialog.findViewById(R.id.txtMessageDelete);
        Button btnDelete = dialog.findViewById(R.id.btnDelete);
        Button btnCancel = dialog.findViewById(R.id.btnCancelDelete);

        txtMessage.setText("Bạn có chắc muốn xóa \"" + nameNote + "\"?");

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnDelete.setOnClickListener(v -> {
            String sql = "DELETE FROM " + DatabaseHandler.TABLE_NOTES +
                    " WHERE " + DatabaseHandler.COL_ID + " = " + idNote;
            databaseHandler.queryData(sql);
            loadData();
            dialog.dismiss();
        });

        dialog.show();
    }


    private void loadData() {
        arrayList.clear();
        Cursor cursor = databaseHandler.getData("SELECT * FROM " + DatabaseHandler.TABLE_NOTES);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String name = cursor.getString(1);
            arrayList.add(new NotesModel(id, name));
        }
        cursor.close();
        adapter.notifyDataSetChanged();

        // Cập nhật số lượng công việc
        if (txtCount != null) {
            txtCount.setText("Số công việc: " + arrayList.size());
        }
    }
}
