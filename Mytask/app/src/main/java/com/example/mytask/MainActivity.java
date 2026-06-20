package com.example.mytask;

import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room3.Room;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private NoteDatabase db;
    private NotesAdapter adapter;
    private EditText titleEdit, descEdit;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = Room.databaseBuilder(getApplicationContext(),
                NoteDatabase.class, "notes-db").build();

        recyclerView = findViewById(R.id.recyclerView);
        titleEdit = findViewById(R.id.titleEdit);
        descEdit = findViewById(R.id.descEdit);
        Button saveBtn = findViewById(R.id.saveBtn);

        adapter = new NotesAdapter(note -> {
            Intent intent = new Intent(this, detailsactivity.class);
            intent.putExtra("title", note.title);
            intent.putExtra("desc", note.description);
            intent.putExtra("date", note.date);
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        saveBtn.setOnClickListener(v -> saveNote());
        loadNotes();
    }

    private void saveNote() {
        String title = titleEdit.getText().toString().trim();
        String desc = descEdit.getText().toString().trim();
        if (title.isEmpty()) return;

        String date = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(new Date());
        Note note = new Note(title, desc, date);

        Executors.newSingleThreadExecutor().execute(() -> {
            db.noteDao().insert(note);
            runOnUiThread(() -> {
                titleEdit.setText("");
                descEdit.setText("");
                loadNotes();
            });
        });
    }

    private void loadNotes() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Note> notes = db.noteDao().getAllNotes();
            runOnUiThread(() -> adapter.setNotes(notes));
        });
    }
}