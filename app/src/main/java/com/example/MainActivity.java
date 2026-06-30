package com.example.zaiceva23102;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String login = getIntent().getStringExtra("USER_LOGIN");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 60, 60, 60);
        layout.setBackgroundColor(Color.parseColor("#F5F5F5"));

        TextView textViewGreeting = new TextView(this);
        textViewGreeting.setText("👋 Привет, " + login + "!");
        textViewGreeting.setTextSize(24);
        textViewGreeting.setTypeface(null, android.graphics.Typeface.BOLD);
        textViewGreeting.setGravity(Gravity.CENTER);
        textViewGreeting.setPadding(20, 20, 20, 40);
        textViewGreeting.setTextColor(Color.parseColor("#333333"));
        layout.addView(textViewGreeting);

        // === КНОПКИ ===
        Button buttonCamera = createButton("📷 Открыть камеру", "#FF5722");
        Button buttonMaps = createButton("🗺️ Открыть карты", "#4CAF50");
        Button buttonPhone = createButton("📞 Позвонить", "#3F51B5");
        Button buttonWeb = createButton("🌐 Открыть веб-страницу", "#9C27B0");
        Button buttonToThird = createButton("➡️ Перейти на 3-й экран", "#FF9800");

        layout.addView(buttonCamera);
        layout.addView(buttonMaps);
        layout.addView(buttonPhone);
        layout.addView(buttonWeb);
        layout.addView(buttonToThird);

        setContentView(layout);

        buttonCamera.setOnClickListener(v -> {
            Intent intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
            startActivity(intent);
        });

        buttonMaps.setOnClickListener(v -> {
            Uri location = Uri.parse("geo:55.7558,37.6173?q=55.7558,37.6173");
            Intent intent = new Intent(Intent.ACTION_VIEW, location);
            startActivity(intent);
        });

        buttonPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+71234567890"));
            startActivity(intent);
        });

        buttonWeb.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://www.google.com"));
            startActivity(intent);
        });

        buttonToThird.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            startActivity(intent);
        });
    }

    private Button createButton(String text, String color) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(16);
        button.setTextColor(Color.WHITE);
        button.setBackgroundColor(Color.parseColor(color));
        button.setPadding(30, 20, 30, 20);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 15, 0, 15);
        button.setLayoutParams(params);

        return button;
    }
}