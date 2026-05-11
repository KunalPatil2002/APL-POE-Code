package com.example.a22updatedata;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{


    EditText oldName, newName;
    Button btnUpdate, btnShow;
    TextView txtResult;
    SQLiteDatabase db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        oldName = findViewById(R.id.oldName);
        newName = findViewById(R.id.newName);
        txtResult = findViewById(R.id.txtResult);
        btnShow = findViewById(R.id.btnShow);
        btnUpdate = findViewById(R.id.btnUpdate);

        db = openOrCreateDatabase(
                "StudentDB",
                MODE_PRIVATE,
                null
        );

        db.execSQL("CREATE TABLE IF NOT EXISTS Student(name Text)");

        db.execSQL(
                "INSERT INTO Student VALUES('Kunal')"
        );

        btnUpdate.setOnClickListener(v->{
            String oldNameStr = oldName.getText().toString();
            String newNameStr = newName.getText().toString();



            db.execSQL("UPDATE Student SET name ='"+ newNameStr + "'WHERE name ='" + oldNameStr +"'");

            Toast.makeText(this, "Name Updated Successfully", Toast.LENGTH_SHORT).show();
        });

        btnShow.setOnClickListener(v->{
            Cursor c = db.rawQuery("SELECT * FROM Student",null);
            txtResult.setText("");
            while(c.moveToNext()){
                txtResult.append(c.getString(0)+ "\n");
            }
        });



    }
}
