package com.example.a26calculator;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);

        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);

        txtResult = findViewById(R.id.txtResult);

        btnAdd.setOnClickListener(v -> {

            int a = Integer.parseInt(
                    num1.getText().toString());

            int b = Integer.parseInt(
                    num2.getText().toString());

            txtResult.setText(
                    "Result : " + (a + b));
        });

        btnSub.setOnClickListener(v -> {

            int a = Integer.parseInt(
                    num1.getText().toString());

            int b = Integer.parseInt(
                    num2.getText().toString());

            txtResult.setText(
                    "Result : " + (a - b));
        });

        btnMul.setOnClickListener(v -> {

            int a = Integer.parseInt(
                    num1.getText().toString());

            int b = Integer.parseInt(
                    num2.getText().toString());

            txtResult.setText(
                    "Result : " + (a * b));
        });

        btnDiv.setOnClickListener(v -> {

            int a = Integer.parseInt(
                    num1.getText().toString());

            int b = Integer.parseInt(
                    num2.getText().toString());

            txtResult.setText(
                    "Result : " + (a / b));
        });
    }
}