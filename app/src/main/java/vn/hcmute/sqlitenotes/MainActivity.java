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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHandler databaseHandler;
    ListView lvListView;
    ArrayList<NotesModel> arrayList;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHandler = new DatabaseHandler(this);

        lvListView = findViewById(R.id.lvListView);
        arrayList = new ArrayList<>();
        adapter = new NotesAdapter(this, R.layout.item_note, arrayList);
        lvListView.setAdapter(adapter);

        // NÚT THÊM NOTES
        Button btnAddNote = findViewById(R.id.btnAddNote);
        btnAddNote.setOnClickListener(v -> showDialogAdd());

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
        final EditText edtName = new EditText(this);
        edtName.setText(oldName);

        new AlertDialog.Builder(this)
                .setTitle("Cập nhật công việc")
                .setView(edtName)
                .setPositiveButton("Lưu", (dialog, which) -> {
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
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    public void showDialogDelete(int idNote, String nameNote) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa công việc")
                .setMessage("Bạn có chắc muốn xóa \"" + nameNote + "\"?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    String sql = "DELETE FROM " + DatabaseHandler.TABLE_NOTES +
                            " WHERE " + DatabaseHandler.COL_ID + " = " + idNote;
                    databaseHandler.queryData(sql);
                    loadData();
                })
                .setNegativeButton("Hủy", null)
                .show();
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
    }
}
