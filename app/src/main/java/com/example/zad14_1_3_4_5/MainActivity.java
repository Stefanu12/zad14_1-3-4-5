package com.example.zad14_1_3_4_5;
import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper dbHelper;
    EditText titleInput, noteInput, idDel, idUpd, newNote;
    TextView notesDisplay;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        titleInput = findViewById(R.id.titleInput);
        noteInput = findViewById(R.id.noteInput);
        notesDisplay = findViewById(R.id.notesDisplay);
        idDel = findViewById(R.id.idDel);
        idUpd = findViewById(R.id.idUpd);
        newNote = findViewById(R.id.newNote);

        findViewById(R.id.saveBtn).setOnClickListener(v -> addNote());
        findViewById(R.id.delBtn).setOnClickListener(v -> delNote());
        findViewById(R.id.updBtn).setOnClickListener(v -> updNote());
        loadNotes();
    }

    void addNote() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.COLUMN_TITLE, titleInput.getText().toString());
        v.put(DatabaseHelper.COLUMN_NOTE, noteInput.getText().toString());
        db.insert(DatabaseHelper.TABLE_NOTES, null, v);
        db.close();
        titleInput.setText(""); noteInput.setText("");
        loadNotes();
    }

    void delNote() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_NOTES, DatabaseHelper.COLUMN_ID + "=?", new String[]{idDel.getText().toString()});
        db.close();
        idDel.setText("");
        loadNotes();
    }

    void updNote() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.COLUMN_NOTE, newNote.getText().toString());
        db.update(DatabaseHelper.TABLE_NOTES, v, DatabaseHelper.COLUMN_ID + "=?", new String[]{idUpd.getText().toString()});
        db.close();
        idUpd.setText(""); newNote.setText("");
        loadNotes();
    }

    void loadNotes() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_NOTES, null, null, null, null, null, null);
        StringBuilder s = new StringBuilder();
        while (c.moveToNext()) {
            s.append(c.getInt(0)).append(". ")
                    .append(c.getString(1)).append(" - ")
                    .append(c.getString(2)).append("\n");
        }
        c.close(); db.close();
        notesDisplay.setText(s.toString());
    }
}

