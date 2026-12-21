package com.example.trivia;

import static com.example.trivia.FirebaseRef.refAuth;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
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

public class Sign_In extends AppCompatActivity {

    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;

    boolean isOn =false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button BUp = findViewById(R.id.SignUp);
        Button BIn = findViewById(R.id.SignIn);

        BUp.setOnClickListener(view -> {
            Intent intent  = new Intent(this, Sign_up.class);
            startActivity(intent);
        });

        Switch RememberMe = findViewById(R.id.RememberMe);
        RememberMe.setOnClickListener(view ->{
            isOn = RememberMe.isChecked();
        });

        sharedPref = getSharedPreferences( "filename", Context.MODE_PRIVATE);
        editor = sharedPref.edit();
        TextView Email = findViewById(R.id.Email);
        TextView Password = findViewById(R.id.Password);
        Email.setText(sharedPref.getString("Email", null));
        Password.setText(sharedPref.getString("Password", null));

        BIn.setOnClickListener(view -> {
            if (Email.getText().toString().isEmpty() || Password.getText().toString().isEmpty()){
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            }
            else{

            }
                if (isOn){
                    editor.putString("email", Email.getText().toString());
                    editor.putString("password", Password.getText().toString());
                    editor.apply();
                }

                refAuth.signInWithEmailAndPassword (Email.getText().toString(), Password.getText().toString())
                        .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    FirebaseUser user = refAuth.getCurrentUser();
                                    Intent intent = new Intent(Sign_In.this, Main_Menu.class);
                                    startActivity(intent);

                                } else {
                                    Toast.makeText(Sign_In.this," “Error. Please try again later", Toast.LENGTH_LONG).show();
                                }
                            }
        });








    });



    }
}