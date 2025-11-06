package com.example.dailytask3_rolebase_system;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AutoCompleteTextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;
public class registerpage extends AppCompatActivity {

    private TextInputEditText emailEditText, passwordEditText;
    private AutoCompleteTextView roleAutoComplete;
    private Button registerButton;
    private FirebaseAuth mAuth;
    private final String[] roles = {"Select Role", "user", "admin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_registerpage);

        emailEditText = findViewById(R.id.email_);
        passwordEditText = findViewById(R.id.pass_);
        roleAutoComplete = findViewById(R.id.roleAutoComplete);
        registerButton = findViewById(R.id.reg_btn);

        mAuth = FirebaseAuth.getInstance();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, roles);
        roleAutoComplete.setAdapter(adapter);

        registerButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();
            String selectedRole = roleAutoComplete.getText().toString();

            if (TextUtils.isEmpty(email)) {
                Toast.makeText(registerpage.this, "Please enter email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (TextUtils.isEmpty(password)) {
                Toast.makeText(registerpage.this, "Please enter password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedRole.equals("Select Role") || selectedRole.isEmpty()) {
                Toast.makeText(registerpage.this, "Please select a role", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            FirebaseUser firebaseUser = mAuth.getCurrentUser();

                            if (firebaseUser != null) {
                                DatabaseReference userRef = FirebaseDatabase.getInstance()
                                        .getReference("users")
                                        .child(firebaseUser.getUid());

                                HashMap<String, Object> userMap = new HashMap<>();
                                userMap.put("email", email);
                                userMap.put("role", selectedRole.toLowerCase());

                                userRef.setValue(userMap).addOnCompleteListener(roleTask -> {
                                    if (roleTask.isSuccessful()) {
                                        Intent intent;
                                        switch (selectedRole.toLowerCase()) {
                                            case "admin":
                                                intent = new Intent(registerpage.this, admin_page.class);
                                                break;
                                            case "user":
                                                intent = new Intent(registerpage.this, userpage.class);
                                                break;
                                            default:
                                                Toast.makeText(registerpage.this, "Unknown role", Toast.LENGTH_SHORT).show();
                                                return;
                                        }

                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Toast.makeText(registerpage.this, "Failed to save role: " + roleTask.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                });
                            }
                        } else {
                            Toast.makeText(registerpage.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }
}

















































































