package com.example.dokonczenie_aplikacjahasla;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText emailEdit = findViewById(R.id.emailText);
        EditText passwordEdit = findViewById(R.id.hasloPodajText);
        EditText repeatPasswordEdit = findViewById(R.id.halsoPowtorzText);
        Button confirmButton = findViewById(R.id.buttonConfirm);
        TextView welcomeText = findViewById(R.id.tvWelcome);
        Button checkPassword = findViewById(R.id.buttonCheckPassword);
        TextView passwordTextUpperCase = findViewById(R.id.tvPasswordCheckUpperCase);
        TextView passwordTextLowerCase = findViewById(R.id.tvPasswordCheckLowerCase);
        TextView passwordTextSpecialCase = findViewById(R.id.tvPasswordCheckSpecialCase);
        TextView passwordTextLength = findViewById(R.id.tvPasswordCheckLength);
        TextView passwordTextNumber = findViewById(R.id.tvPasswordCheckNumber); // DODANE
        String specialCases = "!@#$%^&*()-_+={}][;:<>,.?/~`";

        confirmButton.setOnClickListener(v -> {
            String email = emailEdit.getText().toString();
            String password = passwordEdit.getText().toString();
            String repeatPassword = repeatPasswordEdit.getText().toString();
            String message;

            if (!email.contains("@")) {
                message = "email musi zawierac @";
            } else if (!password.equals(repeatPassword)) {
                message = "Hasla sie roznia";
            } else {
                message = "Witaj: " + email;
            }

            welcomeText.setText(message);
        });

        checkPassword.setOnClickListener(v -> {
            String password = passwordEdit.getText().toString();

            // Sprawdzanie dużej litery
            boolean hasUpper = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isUpperCase(c)) {
                    hasUpper = true;
                    break;
                }
            }
            if (!hasUpper) {
                passwordTextUpperCase.setTextColor(Color.rgb(255, 0, 0));
            } else {
                passwordTextUpperCase.setTextColor(Color.rgb(0, 225, 0));
            }

            // Sprawdzanie małej litery
            boolean hasLower = false;
            for(int i = 0; i < password.length(); i++){
                char c = password.charAt(i);
                if(Character.isLowerCase(c)){
                    hasLower = true;
                    break;
                }
            }
            if(!hasLower){
                passwordTextLowerCase.setTextColor(Color.rgb(255,0,0));
            }
            else{
                passwordTextLowerCase.setTextColor(Color.rgb(0,255,0));
            }

            // Sprawdzanie znaków specjalnych
            boolean hasSpecialCase = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (specialCases.indexOf(c) != -1) {
                    hasSpecialCase = true;
                    break;
                }
            }
            if (!hasSpecialCase) {
                passwordTextSpecialCase.setTextColor(Color.rgb(255,0,0));
            } else {
                passwordTextSpecialCase.setTextColor(Color.rgb(0,255,0));
            }

            // Sprawdzanie długości
            if(password.length() >= 12){
                passwordTextLength.setTextColor(Color.rgb(0,255,0));
            }
            else{
                passwordTextLength.setTextColor(Color.rgb(255,0,0));
            }

            // Sprawdzanie cyfry
            boolean hasNumber = false;
            for(int i = 0; i < password.length(); i++){
                char c = password.charAt(i);
                if(Character.isDigit(c)){
                    hasNumber = true;
                    break;
                }
            }
            if(!hasNumber){
                passwordTextNumber.setTextColor(Color.rgb(255,0,0));
            }
            else{
                passwordTextNumber.setTextColor(Color.rgb(0,255,0));
            }
        });
    }
}