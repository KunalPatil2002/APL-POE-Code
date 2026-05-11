package com.example.a23dataintofile;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity{

    EditText edtData;
    Button btnSave, btnShow;

    TextView txtResult;
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSave = findViewById(R.id.btnSave);
        edtData = findViewById(R.id.edtdata);
        txtResult = findViewById(R.id.txtResult);
        btnShow = findViewById(R.id.btnShow);

        btnSave.setOnClickListener(v->{
            String data = edtData.getText().toString();

            try{
                FileOutputStream fos = openFileOutput("myfile.txt",MODE_PRIVATE);

                fos.write(data.getBytes());

                fos.close();

                Toast.makeText(this, "Data is written in file", Toast.LENGTH_SHORT).show();

            }catch(Exception e){
                e.printStackTrace();
            }
        });

        btnShow.setOnClickListener(v->{
            try{
                FileInputStream fis = openFileInput("myfile.txt");

                int c;
                String temp = "";

                while((c=fis.read())!=-1){
                    temp = temp + Character.toString((char)c);
                }

                txtResult.setText(temp);
                fis.close();

            }catch (Exception e){
                e.printStackTrace();
            }
        });
    }
}
