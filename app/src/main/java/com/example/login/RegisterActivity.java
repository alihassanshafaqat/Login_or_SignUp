package com.example.login;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    EditText email,password,copassword;
    Button signup;
    TextView toast,login;
    FirebaseAuth mAuth;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        email = (EditText) findViewById(R.id.signupmail);
        password = (EditText) findViewById(R.id.firstPassword);
        copassword = (EditText) findViewById(R.id.confirmPassword);
        signup = (Button) findViewById(R.id.btnsignup);
        toast = (TextView) findViewById(R.id.dialog);
        login = (TextView) findViewById(R.id.lgLogin);
        FirebaseApp.initializeApp(this);


        mAuth = FirebaseAuth.getInstance();
        signup.setOnClickListener(v -> {
            if (mAuth.getCurrentUser().isEmailVerified()){
                telling();
            }else {
                registerUser();
            }
        });
        login.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });




    }

    private void telling() {
        String getemail = email.getText().toString().trim();
        String getpassword = password.getText().toString().trim();
        String getcopassword = copassword.getText().toString().trim();

        if (getemail.isEmpty()){
            email.setError("Please Enter Email!");
            email.requestFocus();
            return;
        }

        if (getpassword.isEmpty()){
            password.setError("Please Enter Password!");
            password.requestFocus();
            return;
        }

        if (!getcopassword.equals(getpassword)){
            copassword.setError("Password Not Match!");
            copassword.requestFocus();
            return;
        }
        if (getpassword.length()<6){
            password.setError("Password must be 6 characters long!");
            password.requestFocus();
            return;
        }
        mAuth.signInWithEmailAndPassword(getemail,getpassword).addOnCompleteListener(task -> {
            if (task.isSuccessful()){
                if (mAuth.getCurrentUser().isEmailVerified()){
                    registerUser();
                }else {
                    toast.setTextColor(Color.GREEN);
                    toast.setText("Verification email sent to: " +getemail + "\nPlease check your email spam folder.");
                }
            }

        });
    }

    private void registerUser() {

        String getemail = email.getText().toString().trim();
        String getpassword = password.getText().toString().trim();
        String getcopassword = copassword.getText().toString().trim();

        if (getemail.isEmpty()){
            email.setError("Please Enter Email!");
            email.requestFocus();
            return;
        }

        if (getpassword.isEmpty()){
            password.setError("Please Enter Password!");
            password.requestFocus();
            return;
        }

        if (!getcopassword.equals(getpassword)){
            copassword.setError("Password Not Match!");
            copassword.requestFocus();
            return;
        }
        if (getpassword.length()<6){
            password.setError("Password must be 6 characters long!");
            password.requestFocus();
            return;
        }

        mAuth.createUserWithEmailAndPassword(getemail,getpassword).addOnCompleteListener(task -> {
            if (task.isSuccessful()){
                mAuth.getCurrentUser().sendEmailVerification().addOnCompleteListener(emailtast ->{
                   if (emailtast.isSuccessful()){
                       toast.setText("Verification email sent to: " +getemail);
                   }else {
                       toast.setTextColor(Color.RED);
                       toast.setText("Failed to send verification email");
                   }
                });
            }else {
                toast.setTextColor(Color.RED);
                toast.setText(task.getException().getMessage());
                Log.d("Firebase", task.getException().getMessage());
            }


        });
Log.d("RegEnd", "Yahan tak code chal raha hai");
    }
}
