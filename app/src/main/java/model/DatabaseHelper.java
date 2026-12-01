package model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String BD_NAME = "contatos.bd";
    private static final int BD_VERSION = 1;

    public DatabaseHelper(@Nullable Context context) {
        super(context, BD_NAME, null, BD_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // criação do BD
        db.execSQL("CREATE TABLE contato(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, "+
                "nome TEXT NOT NULL, "+
                "email TEXT, "+
                "telefone TEXT NOT NULL,"+
                "foto TEXT);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // migration - alteração de versão do BD
        db.execSQL("DROP TABLE IF EXISTS contato");
        onCreate(db);
    }
}