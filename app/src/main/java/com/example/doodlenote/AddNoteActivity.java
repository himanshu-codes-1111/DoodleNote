package com.example.doodlenote;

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

public class AddNoteActivity extends AppCompatActivity {

    private EditText etTitle, etDescription;
    private Button btnSaveNote;
    private FirebaseFirestore db;
    private String userId;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSaveNote = findViewById(R.id.btnSaveNote);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        btnSaveNote.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String title = etTitle.getText().toString().trim();
                String content = etDescription.getText().toString().trim();
                long timestamp = System.currentTimeMillis();

                if (title.isEmpty() || content.isEmpty()) {
                    Toast.makeText(AddNoteActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }

                Map<String, Object> note = new HashMap<>();
                note.put("uid", userId);
                note.put("title", title);
                note.put("content", content);
                note.put("createdAt", timestamp);
                note.put("updatedAt", timestamp);

                db.collection("take_notes").add(note)
                        .addOnSuccessListener(documentReference -> finish())
                        .addOnFailureListener(e -> Toast.makeText(AddNoteActivity.this, "Failed to save note", Toast.LENGTH_SHORT).show());
            }
        });
    }
}
