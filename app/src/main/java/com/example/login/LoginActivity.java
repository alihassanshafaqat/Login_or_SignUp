package com.example.login;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.login.MainActivity;
import com.example.login.R;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {


    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvForgotPassword, tvRegister;

    FirebaseAuth mAuth;
    TextView toast;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        etEmail         = findViewById(R.id.etEmail);
        etPassword      = findViewById(R.id.etPassword);
        btnLogin        = findViewById(R.id.btnLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvRegister      = findViewById(R.id.tvRegister);
        toast = findViewById(R.id.dialog1);
        FirebaseApp.initializeApp(this);


        FirebaseAuth.getInstance().setLanguageCode("en");
        mAuth = FirebaseAuth.getInstance();

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndLogin();
            }
        });

        tvForgotPassword.setOnClickListener(reset -> {
            forgetPassword();

        });


        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void forgetPassword() {
        String getemail = etEmail.getText().toString().trim();
        if (getemail.isEmpty()){
            etEmail.setError("Please Enter Email!");
            etEmail.requestFocus();
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(getemail).matches()) {
            etEmail.setError("Email is not valid!");
            etEmail.requestFocus();
            return;
        }
        mAuth.sendPasswordResetEmail(getemail).addOnCompleteListener(task -> {
            if (task.isSuccessful()){
                toast.setTextColor(Color.GREEN);
                toast.setText("Password reset email sent to: " +getemail);
            }else {
                toast.setText("Failed to send password reset email");
            }
        });

    }

    private void validateAndLogin() {
        String getemail    = etEmail.getText().toString().trim();
        String getpassword = etPassword.getText().toString().trim();


        if (TextUtils.isEmpty(getemail)) {
            etEmail.setError("Please Enter Email!");
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(getpassword)) {
            etPassword.setError("Please Enter Password!");
            etPassword.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(getemail).matches()) {
            etEmail.setError("Email is not valid!");
            etEmail.requestFocus();
            return;
        }

        if (getpassword.length() < 6) {
            etPassword.setError("Password must be 6 characters long!");
            etPassword.requestFocus();
            return;
        }

       mAuth.signInWithEmailAndPassword(getemail,getpassword).addOnCompleteListener(task-> {
           if (task.isSuccessful()){
               if (mAuth.getCurrentUser().isEmailVerified()){
                   Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                   startActivity(new Intent(LoginActivity.this, MainActivity.class));
                   finish();
               }else {
                   toast.setText("Email not verified!");
               }
           }else {
               toast.setText("Login Failed!");
           }
       });
        Log.d("LoginEnd", "Yahan tak code chal raha hai");

    }
}
