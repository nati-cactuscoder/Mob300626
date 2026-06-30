package com.example.zaiceva23102;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextLogin;
    private EditText editTextPassword;
    private Button buttonLogin;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // === ГЛАВНЫЙ КОНТЕЙНЕР ===
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(60, 60, 60, 60);
        layout.setBackgroundColor(Color.parseColor("#F5F5F5"));

        // === ЛОГОТИП (КАРТИНКА) ===
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.logo); // ← СВОЯ КАРТИНКА!
        logo.setPadding(20, 20, 20, 20);
        LinearLayout.LayoutParams logoParams = new LinearLayout.LayoutParams(
                250, 250
        );
        logoParams.gravity = Gravity.CENTER;
        logo.setLayoutParams(logoParams);
        layout.addView(logo);

        // === ЗАГОЛОВОК ===
        TextView title = new TextView(this);
        title.setText("Добро пожаловать!");
        title.setTextSize(28);
        title.setTextColor(Color.parseColor("#2196F3"));
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(20, 20, 20, 40);
        layout.addView(title);

        // === ПОЛЕ ЛОГИН ===
        editTextLogin = new EditText(this);
        editTextLogin.setHint("Введите логин");
        editTextLogin.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_user,  // ← ИКОНКА СЛЕВА (user.png)
                0,                   // Сверху (нет)
                0,                   // Справа (нет)
                0                    // Снизу (нет)
        );
        editTextLogin.setTextSize(16);
        editTextLogin.setPadding(30, 20, 30, 20);
        editTextLogin.setBackgroundColor(Color.WHITE);
        editTextLogin.setGravity(Gravity.CENTER_VERTICAL);
        layout.addView(editTextLogin);

        LinearLayout.LayoutParams loginParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        loginParams.setMargins(0, 10, 0, 10);
        editTextLogin.setLayoutParams(loginParams);

        // === ПОЛЕ ПАРОЛЬ ===
        editTextPassword = new EditText(this);
        editTextPassword.setHint("Введите пароль");
        editTextPassword.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.ic_lock,  // ← ИКОНКА СЛЕВА (lock.png)
                0,
                0,
                0
        );
        editTextPassword.setTextSize(16);
        editTextPassword.setPadding(30, 20, 30, 20);
        editTextPassword.setBackgroundColor(Color.WHITE);
        editTextPassword.setInputType(android.text.InputType.TYPE_CLASS_TEXT |
                android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        editTextPassword.setGravity(Gravity.CENTER_VERTICAL);
        layout.addView(editTextPassword);

        LinearLayout.LayoutParams passwordParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        passwordParams.setMargins(0, 10, 0, 30);
        editTextPassword.setLayoutParams(passwordParams);

        // === КНОПКА ВОЙТИ ===
        buttonLogin = new Button(this);
        buttonLogin.setText("ВОЙТИ");
        buttonLogin.setTextSize(18);
        buttonLogin.setTextColor(Color.WHITE);
        buttonLogin.setBackgroundColor(Color.parseColor("#2196F3"));
        buttonLogin.setPadding(30, 20, 30, 20);
        layout.addView(buttonLogin);

        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        buttonParams.setMargins(0, 0, 0, 0);
        buttonLogin.setLayoutParams(buttonParams);

        setContentView(layout);

        dbHelper = new DatabaseHelper(this);

        buttonLogin.setOnClickListener(v -> {
            String login = editTextLogin.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Заполните все поля!", Toast.LENGTH_SHORT).show();
            } else {
                saveUserToDatabase(login, password);
                goToMainScreen(login);
            }
        });
    }

    private void saveUserToDatabase(String login, String password) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL("INSERT INTO users (login, password) VALUES ('" + login + "', '" + password + "')");
        db.close();
    }

    private void goToMainScreen(String login) {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.putExtra("USER_LOGIN", login);
        startActivity(intent);
    }
}