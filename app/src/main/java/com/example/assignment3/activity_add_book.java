package com.example.assignment3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;

import com.google.firebase.firestore.FirebaseFirestore;

public class AddBookActivity extends AppCompatActivity {

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_book);

        db = FirebaseFirestore.getInstance();

        findViewById(R.id.addBtn).setOnClickListener(v -> {
            Book book = new Book(
                    ((EditText)findViewById(R.id.title)).getText().toString(),
                    ((EditText)findViewById(R.id.author)).getText().toString(),
                    ((EditText)findViewById(R.id.isbn)).getText().toString(),
                    ((EditText)findViewById(R.id.year)).getText().toString()
            );

            db.collection("books").add(book);
            finish();
        });
    }
}
