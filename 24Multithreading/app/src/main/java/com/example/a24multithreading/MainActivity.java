package com.example.a24multithreading;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnStart;
    TextView txtResult;
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStart = findViewById(R.id.btnStart);
        txtResult = findViewById(R.id.txtResult);

        btnStart.setOnClickListener(v->{
            Thread thread = new Thread(()->{
                for(int i=0;i<=5;i++){
                    int num = i;

                    runOnUiThread(()->{
                        txtResult.append("Thread: "+num+"\n");
                    });

                    try{
                        Thread.sleep(1000);
                    }catch(Exception e){
                        e.printStackTrace();
                    }

                }
            });

            thread.start();
        });
    }
}
