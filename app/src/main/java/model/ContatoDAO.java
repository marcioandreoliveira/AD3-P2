package model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private SQLiteDatabase database;
    private DatabaseHelper databaseHelper;

    // Construtor - instancia o helper
    public ContatoDAO(Context context) {
        databaseHelper = new DatabaseHelper(context);
    }

    // Abre o database para escrita
    public void open() {
        database = databaseHelper.getWritableDatabase();
    }

    // Fecha o database
    public void close() {
        if (database != null && database.isOpen()) {
            database.close();
        }
        databaseHelper.close();
    }

    // Metodo para inserir novo contato
    public long adicionarContato(Contato contato) {

        ContentValues values = new ContentValues();

        values.put("nome", contato.getNome());
        values.put("email", contato.getEmail());
        values.put("telefone", contato.getTelefone());
        values.put("foto", contato.getFoto());

        return database.insert("contato", null, values);
    }

    // Metodo SELECT - retorna uma lista dos contatos
    public List<Contato> listarContatos() {

        List<Contato> contatos = new ArrayList<>();

        Cursor cursor = database.query(
                "contato",
                null,
                null,
                null,
                null,
                null,
                "nome ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                Contato contato = new Contato();

                contato.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                contato.setNome(cursor.getString(cursor.getColumnIndexOrThrow("nome")));
                contato.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
                contato.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow("telefone")));
                contato.setFoto(cursor.getString(cursor.getColumnIndexOrThrow("foto")));

                contatos.add(contato);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return contatos;
    }

    // Metodo para atualizar um contato
    public int atualizarContato(Contato contato) {

        ContentValues values = new ContentValues();

        values.put("nome", contato.getNome());
        values.put("email", contato.getEmail());
        values.put("telefone", contato.getTelefone());
        values.put("foto", contato.getFoto());

        return database.update(
                "contato",
                values,
                "id=?",
                new String[]{String.valueOf(contato.getId())}
        );
    }

    // Metodo para excluir um contato pelo id
    public void apagarContato(int id) {

        database.delete(
                "contato",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }

    // Metodo SELECT por ID - retorna um contato
    public Contato buscaContatoPorId(int id) {

        Cursor cursor = database.query(
                "contato",
                null,
                "id=?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        );

        Contato contato = null;

        if (cursor.moveToFirst()) {

            contato = new Contato();

            contato.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            contato.setNome(cursor.getString(cursor.getColumnIndexOrThrow("nome")));
            contato.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            contato.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow("telefone")));
            contato.setFoto(cursor.getString(cursor.getColumnIndexOrThrow("foto")));
        }

        cursor.close();

        return contato;
    }
}
