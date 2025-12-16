package com.example.pract9pdd;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ResultsActivity extends Activity {

    TextView tvResult;
    Button btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        tvResult = findViewById(R.id.tvResult);
        btnAbout = findViewById(R.id.btnAbout);

        Intent intent = getIntent();
        boolean isCorrect = intent.getBooleanExtra("isCorrect", false);

        if (isCorrect) {
            tvResult.setText("Правильно!\nМолодец!");
        } else {
            tvResult.setText("Неправильно.\nПравильный ответ: 3 вариант");
        }

        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent aboutIntent = new Intent(ResultsActivity.this, AboutActivity.class);
                startActivity(aboutIntent);
            }
        });
    }
}