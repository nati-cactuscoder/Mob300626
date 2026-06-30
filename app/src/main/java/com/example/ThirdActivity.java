package com.example.zaiceva23102;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 60, 60, 60);
        layout.setBackgroundColor(Color.parseColor("#F5F5F5"));

        TextView title = new TextView(this);
        title.setText("📊 Данные из базы данных");
        title.setTextSize(20);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(20, 20, 20, 40);
        title.setTextColor(Color.parseColor("#2196F3"));
        layout.addView(title);

        TextView textViewData = new TextView(this);
        textViewData.setText("Загрузка данных...");
        textViewData.setTextSize(16);
        textViewData.setPadding(20, 20, 20, 20);
        textViewData.setBackgroundColor(Color.WHITE);
        textViewData.setGravity(Gravity.CENTER);
        layout.addView(textViewData);

        setContentView(layout);

        dbHelper = new DatabaseHelper(this);
        displayUsers(textViewData);
    }

    private void displayUsers(TextView textViewData) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users", null);

        StringBuilder data = new StringBuilder();
        while (cursor.moveToNext()) {
            data.append("ID: ").append(cursor.getInt(0))
                    .append(", Логин: ").append(cursor.getString(1))
                    .append(", Пароль: ").append(cursor.getString(2))
                    .append("\n");
        }
        cursor.close();
        db.close();

        if (data.length() == 0) {
            textViewData.setText("📭 Нет данных");
        } else {
            textViewData.setText(data.toString());
        }
    }
}