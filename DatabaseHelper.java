package com.example.myapplication;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String nom_BDD = "readtick.db";
    public static final int version = 1;
    public static final String table = "sessions";
    public static final String col_id = "id";
    public static final String col_titre = "titreLivre";
    public static final String col_date = "date";
    public static final String col_duree = "duree";
    public static final String col_pages = "pages";
    public static final String col_notes = "notes";

    public DatabaseHelper(Context c) {
        super(c, nom_BDD, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + table + " (" +
                col_id    + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                col_titre + " TEXT, " +
                col_date  + " TEXT, " +
                col_duree + " INTEGER, " +
                col_pages + " INTEGER, " +
                col_notes + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + table);
        onCreate(db);
    }

    public void insertSession(Session s) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("INSERT INTO " + table +
                        " (titreLivre, date, duree, pages, notes)" +
                        " VALUES (?,?,?,?,?)",
                new Object[]{
                        s.getTitreLivre(),
                        s.getDate(),
                        s.getDuree(),
                        s.getPages(),
                        s.getNotes()
                });
        db.close();
    }

    public ArrayList<Session> getAllSessions() {
        ArrayList<Session> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + table, null);

        if (cursor.moveToFirst()) {
            do {
                Session s = new Session(
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getString(5)
                );
                s.setId(cursor.getInt(0));
                liste.add(s);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return liste;
    }

    public void updateSession(Session s) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("UPDATE " + table +
                        " SET titreLivre=?, date=?, duree=?, pages=?, notes=?" +
                        " WHERE id=?",
                new Object[]{
                        s.getTitreLivre(),
                        s.getDate(),
                        s.getDuree(),
                        s.getPages(),
                        s.getNotes(),
                        s.getId()
                });
        db.close();
    }

    public void supprimerSession(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + table +
                        " WHERE id=?",
                new Object[]{id});
        db.close();
    }
}