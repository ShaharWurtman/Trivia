package com.example.trivia;

import static com.example.trivia.FirebaseRef.refAuth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;

import org.jspecify.annotations.NonNull;

public class Sign_up extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button BUp = findViewById(R.id.SignUp);
        Button BIn = findViewById(R.id.SignIn);

        BIn.setOnClickListener(view -> {
            Intent intent = new Intent(this, Sign_In.class);
            startActivity(intent);
        });
        BUp.setOnClickListener(view -> {

            TextView Email = findViewById(R.id.Email);
            TextView Password = findViewById(R.id.Password);
            if (Email.getText().toString().isEmpty() || Password.getText().toString().isEmpty()){
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            }
            else{
                refAuth.createUserWithEmailAndPassword(Email.getText().toString(), Password.getText().toString()).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            FirebaseUser user = refAuth.getCurrentUser();
                            Toast.makeText(Sign_up.this, user.getUid(), Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(Sign_up.this, Main_Menu.class);
                            startActivity(intent);
                        }
                        else {
                            Toast.makeText(Sign_up.this," “Error. Please try again later", Toast.LENGTH_LONG).show();
                        }

                    }

                });
            }

        });






    }


}