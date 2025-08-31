package com.example.doodlenote;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class FirebaseHelper {
    private FirebaseFirestore db;
    private CollectionReference notesRef;
    private FirebaseUser user;

    public FirebaseHelper() {
        db = FirebaseFirestore.getInstance();
        user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null) {
            notesRef = db.collection("take_notes");
        }
    }

    public CollectionReference getNotesRef() {
        return notesRef;
    }
}
