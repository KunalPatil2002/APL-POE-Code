package com.example.a27seekbar;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{
    SeekBar seekBar;
    TextView txtValue;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        seekBar = findViewById(R.id.seekBar);
        txtValue = findViewById(R.id.txtValue);

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener(){
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser){
                        txtValue.setText("Value: "+progress);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar){};

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar){};
                }
        );

    }
}
