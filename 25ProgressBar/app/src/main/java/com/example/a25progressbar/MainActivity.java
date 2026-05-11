package com.example.a25progressbar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    ProgressBar progressBar;
    Button btnStart;
    TextView txtProgress;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        btnStart = findViewById(R.id.btnStart);
        txtProgress = findViewById(R.id.txtProgress);

        btnStart.setOnClickListener(v->{
            Thread thread = new Thread(()->{
               for(int i=0;i<=100; i+=10){
                   int progress = i;
                   runOnUiThread(()->{
                       progressBar.setProgress(progress);
                       txtProgress.setText(progress+ " %");

                   });

                   try {
                       Thread.sleep(500);
                   }catch (Exception e){
                       e.printStackTrace();
                   }
               }


            });
            thread.start();
        });


    }
}
