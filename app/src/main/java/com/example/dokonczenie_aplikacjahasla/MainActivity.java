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

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private final String SPECIAL_CHARS = "!@#$%^&*()-_+={}][;:<>,.?/~`";
    private final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final String NUMBERS = "0123456789";
    private final Random random = new Random();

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
        Button generatePassword = findViewById(R.id.buttonGeneratePassword);
        TextView passwordTextUpperCase = findViewById(R.id.tvPasswordCheckUpperCase);
        TextView passwordTextLowerCase = findViewById(R.id.tvPasswordCheckLowerCase);
        TextView passwordTextSpecialCase = findViewById(R.id.tvPasswordCheckSpecialCase);
        TextView passwordTextLength = findViewById(R.id.tvPasswordCheckLength);
        TextView passwordTextNumber = findViewById(R.id.tvPasswordCheckNumber);
        TextView tvGeneratedPassword = findViewById(R.id.tvGeneratedPassword); // DODANE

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
            checkPasswordValidations(password, passwordTextUpperCase, passwordTextLowerCase,
                    passwordTextSpecialCase, passwordTextLength, passwordTextNumber);
        });

        generatePassword.setOnClickListener(v -> {
            String generatedPassword = generateStrongPassword();
            passwordEdit.setText(generatedPassword);
            repeatPasswordEdit.setText(generatedPassword);

            // DODANE: Wyświetlenie wygenerowanego hasła
            tvGeneratedPassword.setText("Wygenerowane hasło: " + generatedPassword);
            tvGeneratedPassword.setTextColor(Color.rgb(0, 100, 0)); // Ciemnozielony kolor

            // Automatyczne sprawdzenie wygenerowanego hasła
            checkPasswordValidations(generatedPassword, passwordTextUpperCase, passwordTextLowerCase,
                    passwordTextSpecialCase, passwordTextLength, passwordTextNumber);
        });
    }

    private String generateStrongPassword() {
        int length = 12;
        StringBuilder password = new StringBuilder();

        password.append(getRandomChar(UPPERCASE));
        password.append(getRandomChar(LOWERCASE));
        password.append(getRandomChar(SPECIAL_CHARS));
        password.append(getRandomChar(NUMBERS));

        String allChars = UPPERCASE + LOWERCASE + SPECIAL_CHARS + NUMBERS;
        for (int i = 4; i < length; i++) {
            password.append(getRandomChar(allChars));
        }

        return shuffleString(password.toString());
    }

    private char getRandomChar(String charSet) {
        return charSet.charAt(random.nextInt(charSet.length()));
    }

    private String shuffleString(String input) {
        char[] characters = input.toCharArray();
        for (int i = 0; i < characters.length; i++) {
            int randomIndex = random.nextInt(characters.length);
            char temp = characters[i];
            characters[i] = characters[randomIndex];
            characters[randomIndex] = temp;
        }
        return new String(characters);
    }

    private void checkPasswordValidations(String password, TextView upperView, TextView lowerView,
                                          TextView specialView, TextView lengthView, TextView numberView) {
        // Sprawdzanie dużej litery
        boolean hasUpper = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpper = true;
                break;
            }
        }
        upperView.setTextColor(hasUpper ? Color.rgb(0, 255, 0) : Color.rgb(255, 0, 0));

        // Sprawdzanie małej litery
        boolean hasLower = false;
        for(int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(Character.isLowerCase(c)){
                hasLower = true;
                break;
            }
        }
        lowerView.setTextColor(hasLower ? Color.rgb(0, 255, 0) : Color.rgb(255, 0, 0));

        // Sprawdzanie znaków specjalnych
        boolean hasSpecialCase = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (SPECIAL_CHARS.indexOf(c) != -1) {
                hasSpecialCase = true;
                break;
            }
        }
        specialView.setTextColor(hasSpecialCase ? Color.rgb(0, 255, 0) : Color.rgb(255, 0, 0));

        // Sprawdzanie długości
        boolean hasValidLength = password.length() >= 12;
        lengthView.setTextColor(hasValidLength ? Color.rgb(0, 255, 0) : Color.rgb(255, 0, 0));

        // Sprawdzanie cyfry
        boolean hasNumber = false;
        for(int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(Character.isDigit(c)){
                hasNumber = true;
                break;
            }
        }
        numberView.setTextColor(hasNumber ? Color.rgb(0, 255, 0) : Color.rgb(255, 0, 0));
    }
}