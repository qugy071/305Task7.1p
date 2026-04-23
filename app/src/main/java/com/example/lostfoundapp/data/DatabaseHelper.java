package com.example.lostfoundapp.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "lost_found.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_ADVERTS = "adverts";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_POST_TYPE = "post_type";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_PHONE = "phone";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_ADVERT_DATE = "advert_date";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_IMAGE_URI = "image_uri";
    public static final String COLUMN_CREATED_AT = "created_at";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_ADVERTS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_POST_TYPE + " TEXT NOT NULL, "
                + COLUMN_NAME + " TEXT NOT NULL, "
                + COLUMN_PHONE + " TEXT NOT NULL, "
                + COLUMN_DESCRIPTION + " TEXT NOT NULL, "
                + COLUMN_ADVERT_DATE + " TEXT NOT NULL, "
                + COLUMN_LOCATION + " TEXT NOT NULL, "
                + COLUMN_CATEGORY + " TEXT NOT NULL, "
                + COLUMN_IMAGE_URI + " TEXT NOT NULL, "
                + COLUMN_CREATED_AT + " TEXT NOT NULL"
                + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADVERTS);
        onCreate(db);
    }

    public long insertAdvert(Advert advert) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_POST_TYPE, advert.getPostType());
        values.put(COLUMN_NAME, advert.getName());
        values.put(COLUMN_PHONE, advert.getPhone());
        values.put(COLUMN_DESCRIPTION, advert.getDescription());
        values.put(COLUMN_ADVERT_DATE, advert.getAdvertDate());
        values.put(COLUMN_LOCATION, advert.getLocation());
        values.put(COLUMN_CATEGORY, advert.getCategory());
        values.put(COLUMN_IMAGE_URI, advert.getImageUri());
        values.put(COLUMN_CREATED_AT, advert.getCreatedAt());
        return db.insert(TABLE_ADVERTS, null, values);
    }

    public List<Advert> getAllAdverts() {
        List<Advert> adverts = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.query(TABLE_ADVERTS, null, null, null, null, null,
                COLUMN_CREATED_AT + " DESC")) {
            while (cursor.moveToNext()) {
                adverts.add(cursorToAdvert(cursor));
            }
        }
        return adverts;
    }

    public Advert getAdvertById(int advertId) {
        SQLiteDatabase db = getReadableDatabase();
        String selection = COLUMN_ID + " = ?";
        String[] selectionArgs = {String.valueOf(advertId)};

        try (Cursor cursor = db.query(TABLE_ADVERTS, null, selection, selectionArgs,
                null, null, null)) {
            if (cursor.moveToFirst()) {
                return cursorToAdvert(cursor);
            }
        }
        return null;
    }

    public List<Advert> getAdvertsByCategory(String category) {
        if (category == null || category.trim().isEmpty() || "All categories".equals(category)) {
            return getAllAdverts();
        }

        List<Advert> adverts = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String selection = COLUMN_CATEGORY + " = ?";
        String[] selectionArgs = {category};

        try (Cursor cursor = db.query(TABLE_ADVERTS, null, selection, selectionArgs, null, null,
                COLUMN_CREATED_AT + " DESC")) {
            while (cursor.moveToNext()) {
                adverts.add(cursorToAdvert(cursor));
            }
        }
        return adverts;
    }

    public int deleteAdvert(int advertId) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_ADVERTS, COLUMN_ID + " = ?", new String[]{String.valueOf(advertId)});
    }

    private Advert cursorToAdvert(Cursor cursor) {
        return new Advert(
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_POST_TYPE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ADVERT_DATE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_URI)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT))
        );
    }
}
