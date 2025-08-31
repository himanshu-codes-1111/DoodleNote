package com.example.doodlenote;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class EditNoteActivity extends AppCompatActivity {

    private EditText etEditTitle, etEditDescription;
    private Button btnSaveChanges, btnDeleteNote;
    private FirebaseFirestore db;
    private String noteId, userId;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        etEditTitle = findViewById(R.id.etEditTitle);
        etEditDescription = findViewById(R.id.etEditDescription);
        btnSaveChanges = findViewById(R.id.btnSaveChanges);
        btnDeleteNote = findViewById(R.id.btnDeleteNote);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        Intent intent = getIntent();
        noteId = intent.getStringExtra("noteId");
        etEditTitle.setText(intent.getStringExtra("title"));
        etEditDescription.setText(intent.getStringExtra("content"));

        if (noteId == null || noteId.isEmpty()) {
            Toast.makeText(this, "Error: Note ID is missing", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        btnSaveChanges.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                updateNote();
            }
        });

        btnDeleteNote.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                deleteNote();
            }
        });
    }

    private void updateNote() {
        String title = etEditTitle.getText().toString().trim();
        String content = etEditDescription.getText().toString().trim();

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(EditNoteActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> updatedNote = new HashMap<>();
        updatedNote.put("title", title);
        updatedNote.put("content", content);
        updatedNote.put("updatedAt", System.currentTimeMillis());

        db.collection("take_notes").document(noteId)
                .update(updatedNote)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(EditNoteActivity.this, "Note updated", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(EditNoteActivity.this, "Update failed", Toast.LENGTH_LONG).show());
    }

    private void deleteNote() {
        db.collection("take_notes").document(noteId)
                .delete()
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(EditNoteActivity.this, "Note deleted", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(EditNoteActivity.this, "Failed to delete note", Toast.LENGTH_SHORT).show());
    }
}
