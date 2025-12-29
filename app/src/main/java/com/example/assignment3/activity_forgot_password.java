package com.example.assignment3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class activity_forgot_password extends AppCompatActivity {
    EditText email;
    FirebaseAuth auth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        email = findViewById(R.id.email);
        auth = FirebaseAuth.getInstance();

        findViewById(R.id.resetBtn).setOnClickListener(v -> {
            auth.sendPasswordResetEmail(email.getText().toString())
                    .addOnSuccessListener(a ->
                            Toast.makeText(this,"Reset email sent",Toast.LENGTH_SHORT).show()
                    )
                    .addOnFailureListener(e ->
                            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show()
                    );
        });
    }
}