package com.example.assignment3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    RecyclerView recycler;
    ArrayList<Book> list = new ArrayList<>();
    FirebaseFirestore db;
    BookAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(MainActivity.this));

        adapter = new BookAdapter(list);
        recycler.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        findViewById(R.id.addBook).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, activity_add_book.class))
        );

        db.collection("books").get().addOnSuccessListener(query -> {
            list.clear();
            for (DocumentSnapshot d : query) {
                Book b = d.toObject(Book.class);
                b.id = d.getId();
                list.add(b);
            }
            adapter.notifyDataSetChanged();
        });
    }
}












