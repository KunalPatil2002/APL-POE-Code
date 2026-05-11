package com.example.a21displaydata;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    EditText edtEmail;
    Button btnSave, btnShow;

    TextView txtResult;
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtEmail = findViewById(R.id.edtemail);
        btnSave = findViewById(R.id.btnSave);
        btnShow = findViewById(R.id.btnShow);
        txtResult = findViewById(R.id.txtResult);

        SQLiteDatabase db;


        db = openOrCreateDatabase(
                "StudentDB1",
                MODE_PRIVATE,
                null
        );

        db.execSQL("CREATE TABLE IF NOT EXISTS Student(Email TEXT)");

        btnSave.setOnClickListener(v->{
            String email = edtEmail.getText().toString();

            db.execSQL("INSERT INTO Student VALUES('" + email + "')");

            Toast.makeText(this, "Data Inserted", Toast.LENGTH_SHORT).show();

            edtEmail.setText("");
        });

        btnShow.setOnClickListener(v->{
            Cursor c = db.rawQuery("SELECT * FROM Student",null);

            txtResult.setText("");

            while(c.moveToNext()){
                txtResult.setText(c.getString(0)+ "\n");
            }
        });
    }
}
