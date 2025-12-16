package com.example.pract9pdd;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class QuizActivity extends Activity implements View.OnClickListener {

    Button btnAnswer1, btnAnswer2, btnAnswer3, btnAnswer4;
    TextView tvQuestion;
    ImageView imageView;

    int correctAnswer = 3;
    boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        imageView = findViewById(R.id.imageView);
        btnAnswer1 = findViewById(R.id.btnAnswer1);
        btnAnswer2 = findViewById(R.id.btnAnswer2);
        btnAnswer3 = findViewById(R.id.btnAnswer3);
        btnAnswer4 = findViewById(R.id.btnAnswer4);

        btnAnswer1.setOnClickListener(this);
        btnAnswer2.setOnClickListener(this);
        btnAnswer3.setOnClickListener(this);
        btnAnswer4.setOnClickListener(this);


        imageView.setImageResource(R.drawable.traffic);

        tvQuestion.setText("Для поворота налево Вы должны уступить дорогу:");
        btnAnswer1.setText("Только легковому автомобилю");
        btnAnswer2.setText("Только грузовому автомобилю");
        btnAnswer3.setText("Обоим транспортным средствам");
        btnAnswer4.setText("Никому");
    }

    @Override
    public void onClick(View v) {
        if (answered) return;
        answered = true;

        int selectedAnswer;
        int id = v.getId();
        if (id == R.id.btnAnswer1) {
            selectedAnswer = 1;
        } else if (id == R.id.btnAnswer2) {
            selectedAnswer = 2;
        } else if (id == R.id.btnAnswer3) {
            selectedAnswer = 3;
        } else if (id == R.id.btnAnswer4) {
            selectedAnswer = 4;
        } else {
            selectedAnswer = 0;
        }

        btnAnswer1.setEnabled(false);
        btnAnswer2.setEnabled(false);
        btnAnswer3.setEnabled(false);
        btnAnswer4.setEnabled(false);

        switch (correctAnswer) {
            case 1: btnAnswer1.setBackgroundColor(Color.GREEN); break;
            case 2: btnAnswer2.setBackgroundColor(Color.GREEN); break;
            case 3: btnAnswer3.setBackgroundColor(Color.GREEN); break;
            case 4: btnAnswer4.setBackgroundColor(Color.GREEN); break;
        }

        if (selectedAnswer != correctAnswer) {
            switch (selectedAnswer) {
                case 1: btnAnswer1.setBackgroundColor(Color.RED); break;
                case 2: btnAnswer2.setBackgroundColor(Color.RED); break;
                case 3: btnAnswer3.setBackgroundColor(Color.RED); break;
                case 4: btnAnswer4.setBackgroundColor(Color.RED); break;
            }
        }

        if (selectedAnswer == correctAnswer) {
            Toast.makeText(this, "Правильно!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Неправильно", Toast.LENGTH_SHORT).show();
        }

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(QuizActivity.this, ResultsActivity.class);
                intent.putExtra("isCorrect", (selectedAnswer == correctAnswer));
                startActivity(intent);
                finish();
            }
        }, 2000);
    }
}