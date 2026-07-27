package com.example.azkary;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "azkary_database.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_MY_AZKAR = "my_azkar";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_CONTENT = "content";
    public static final String COLUMN_REPEAT_COUNT = "repeat_count";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database) {
        String createTableQuery =
                "CREATE TABLE " + TABLE_MY_AZKAR + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_TITLE + " TEXT NOT NULL, " +
                        COLUMN_CONTENT + " TEXT NOT NULL, " +
                        COLUMN_REPEAT_COUNT + " INTEGER NOT NULL" +
                        ")";

        database.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase database,
            int oldVersion,
            int newVersion
    ) {
        database.execSQL(
                "DROP TABLE IF EXISTS " + TABLE_MY_AZKAR
        );

        onCreate(database);
    }

    public long addZikr(
            String title,
            String content,
            int repeatCount
    ) {
        SQLiteDatabase database = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_REPEAT_COUNT, repeatCount);

        long result = database.insert(
                TABLE_MY_AZKAR,
                null,
                values
        );

        database.close();

        return result;
    }

    public Cursor getAllAzkar() {
        SQLiteDatabase database = getReadableDatabase();

        return database.rawQuery(
                "SELECT * FROM " + TABLE_MY_AZKAR +
                        " ORDER BY " + COLUMN_ID + " DESC",
                null
        );
    }

    public Cursor getZikrById(int id) {
        SQLiteDatabase database = getReadableDatabase();

        return database.rawQuery(
                "SELECT * FROM " + TABLE_MY_AZKAR +
                        " WHERE " + COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public int updateZikr(
            int id,
            String title,
            String content,
            int repeatCount
    ) {
        SQLiteDatabase database = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_REPEAT_COUNT, repeatCount);

        int result = database.update(
                TABLE_MY_AZKAR,
                values,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        database.close();

        return result;
    }

    public int deleteZikr(int id) {
        SQLiteDatabase database = getWritableDatabase();

        int result = database.delete(
                TABLE_MY_AZKAR,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        database.close();

        return result;
    }
}