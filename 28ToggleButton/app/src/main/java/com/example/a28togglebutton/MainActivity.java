package com.example.a28togglebutton;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{
    ToggleButton tglbtn;
    TextView txtStatus;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tglbtn = findViewById(R.id.tglbtn);
        txtStatus = findViewById(R.id.txtStatus);

        tglbtn.setOnCheckedChangeListener((buttonView, isChecked)->{
                if(isChecked){
                    txtStatus.setText("Toggle On");
                }
                else{
                    txtStatus.setText("Toggle Off");
                }
        });
    }
}
