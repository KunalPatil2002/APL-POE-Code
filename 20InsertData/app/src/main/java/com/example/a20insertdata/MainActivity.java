package com.example.a20insertdata;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    EditText edtName;
    Button btnSave;

    TextView txtResult;

    SQLiteDatabase db;
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtname);
        btnSave = findViewById(R.id.btnSave);
        txtResult = findViewById(R.id.txtResult);



        db = openOrCreateDatabase(
                "StudentDB",
                MODE_PRIVATE,
                null
        );

        db.execSQL(
                "CREATE TABLE IF NOT EXISTS Student("+
                        "name TEXT)");

        btnSave.setOnClickListener(v->{
            String name = edtName.getText().toString();

            db.execSQL("INSERT INTO Student VALUES('" + name +"')");

            Toast.makeText(this,"Data Inserted Successfully", Toast.LENGTH_SHORT).show();

            Cursor c = db.rawQuery(
                    "SELECT * FROM Student",
                    null
            );
            while(c.moveToNext()){
                txtResult.append(c.getString(0)+"\n");
            }

            edtName.setText("");
        });
    }
}
