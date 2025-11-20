package vn.hcmute.sqlitenotes;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHandler extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "notes.sqlite";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NOTES = "Notes";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "nameNote";

    public DatabaseHandler(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // tạo bảng
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " VARCHAR(255))";
        db.execSQL(sql);

        // insert vài dữ liệu mẫu (cho giống slide)
        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Đi học Android')");
        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Làm bài tập SQLite')");
        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Nộp bài lên UTEx')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // nếu nâng cấp DB thì xoá bảng cũ và tạo lại
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);
        onCreate(db);
    }

    // hàm SELECT
    public Cursor getData(String sql) {
        SQLiteDatabase database = getReadableDatabase();
        return database.rawQuery(sql, null);
    }

    // hàm INSERT/UPDATE/DELETE dùng execSQL
    public void queryData(String sql) {
        SQLiteDatabase database = getWritableDatabase();
        database.execSQL(sql);
    }
}

