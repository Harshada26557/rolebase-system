package com.example.dailytask3_rolebase_system;


import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;
public class MainActivity extends AppCompatActivity {

    private TextInputEditText Email, pass;
    private Button btn;
    private TextView textView;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Email = findViewById(R.id.email_);
        pass = findViewById(R.id.pass_);
        btn = findViewById(R.id.login_);
        textView = findViewById(R.id.register_link);
        mAuth = FirebaseAuth.getInstance();

        // Navigate to registration page
        textView.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, registerpage.class));
        });



        // Login button logic
        btn.setOnClickListener(v -> {
            String email = Email.getText().toString().trim();
            String password = pass.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                Toast.makeText(MainActivity.this, "Please enter email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (TextUtils.isEmpty(password)) {
                Toast.makeText(MainActivity.this, "Please enter password", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            if (user != null) {
                                FirebaseDatabase.getInstance().getReference("users")
                                        .child(user.getUid())
                                        .child("role")
                                        .get()
                                        .addOnSuccessListener(snapshot -> {
                                            String storedRole = snapshot.getValue(String.class);

                                            if (storedRole == null) {
                                                Toast.makeText(MainActivity.this, "Role not found", Toast.LENGTH_SHORT).show();
                                                FirebaseAuth.getInstance().signOut();
                                                return;
                                            }

                                            switch (storedRole.toLowerCase()) {
                                                case "admin":
                                                    startActivity(new Intent(MainActivity.this, admin_page.class));
                                                    break;

                                                case "user":
                                                    startActivity(new Intent(MainActivity.this, userpage.class));
                                                    break;

                                                default:
                                                    Toast.makeText(MainActivity.this, "Invalid role: " + storedRole, Toast.LENGTH_SHORT).show();
                                                    break;
                                            }
                                            finish();
                                        })
                                        .addOnFailureListener(e -> {
                                            Toast.makeText(MainActivity.this, "Failed to fetch the role: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                        });
                            }
                        } else {
                            Toast.makeText(MainActivity.this, "Login failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}

