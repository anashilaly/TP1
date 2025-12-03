package com.example.tp1;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView textViewNumber1;
    private TextView textViewNumber2;
    private TextView textViewResult;
    private Button buttonPlus;
    private Button buttonMinus;
    private Button buttonMultiply;
    private Button buttonGenerate;

    private int number1;
    private int number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewNumber1 = findViewById(R.id.textViewNumber1);
        textViewNumber2 = findViewById(R.id.textViewNumber2);
        textViewResult = findViewById(R.id.textViewResult);
        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonGenerate = findViewById(R.id.buttonGenerate);

        generateNewExercise();

        buttonGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateNewExercise();
            }
        });

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult('+');
            }
        });

        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult('-');
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult('*');
            }
        });
    }


    private void generateNewExercise() {
        Random random = new Random();


        int min = 111;
        int max = 999;

        number1 = random.nextInt(max - min + 1) + min;
        number2 = random.nextInt(max - min + 1) + min;

        textViewNumber1.setText(String.valueOf(number1));
        textViewNumber2.setText(String.valueOf(number2));

        textViewResult.setText(R.string.initial_result);
    }


    private void calculateResult(char operator) {
        long result = 0;
        switch (operator) {
            case '+':
                result = number1 + number2;
                break;
            case '-':
                result = number1 - number2;
                break;
            case '*':
                result = (long) number1 * number2;
                break;
        }

        textViewResult.setText(String.valueOf(result));
    }
}