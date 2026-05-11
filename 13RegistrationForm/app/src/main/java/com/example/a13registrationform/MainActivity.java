package com.example.a13registrationform;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtname, edtemail;
    TextView txtResult;
    RadioButton rdmale, rdfemale;
    CheckBox chread, chGym;
    ToggleButton tglbtn;

    RadioGroup rdgrp;

    Button btnSubmit;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtname = findViewById(R.id.edtname);
        edtemail = findViewById(R.id.edtemail);

        rdmale = findViewById(R.id.rdmale);
        rdfemale = findViewById(R.id.rdfemale);

        chread = findViewById(R.id.chread);
        chGym = findViewById(R.id.chGym);

        txtResult = findViewById(R.id.txtResult);

        tglbtn = findViewById(R.id.tglbtn);

        rdgrp = findViewById(R.id.rdbtn);

        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = edtname.getText().toString();
                String email = edtemail.getText().toString();

                // Gender
                int selectedId = rdgrp.getCheckedRadioButtonId();
                RadioButton selectedGender = findViewById(selectedId);
                String gender = (selectedGender != null) ? selectedGender.getText().toString() : "Not Selected";

                // Hobbies
                String hobbies = "";
                if(chread.isChecked()){
                    hobbies += chread.getText().toString() + " ";
                }
                if(chGym.isChecked()){
                    hobbies += chGym.getText().toString() + " ";
                }

                // Toogle Button
                String agreement = (tglbtn.isChecked()) ? "Agreed" : "Not Agreed";


                txtResult.setText(
                        "Name: "+ name + "\n"+
                                "Email: "+ email+ "\n"+
                                "Gender: "+ gender+ "\n"+
                                "Hobbies: "+ hobbies+ "\n"+
                                "Agreement: "+ agreement+ "\n"
                );

            }
        });
    }
}
\