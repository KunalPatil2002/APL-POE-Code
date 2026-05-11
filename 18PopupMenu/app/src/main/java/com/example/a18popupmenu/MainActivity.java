package com.example.a18popupmenu;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    Button btnMenu;
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMenu = findViewById(R.id.btnMenu);

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(MainActivity.this, btnMenu);

                popupMenu.getMenu().add(0,1,0,"Edit");
                popupMenu.getMenu().add(0,2,0,"Update");
                popupMenu.getMenu().add(0,3,0,"Delete");

                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {

                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if(item.getItemId()==1){
                            Toast.makeText(MainActivity.this, "Edit is selected", Toast.LENGTH_SHORT).show();
                        } else if (item.getItemId()==2) {
                            Toast.makeText(MainActivity.this, "Update is selected", Toast.LENGTH_SHORT).show();
                        } else if (item.getItemId()==3) {
                            Toast.makeText(MainActivity.this, "Delete is selected", Toast.LENGTH_SHORT).show();
                        }
                        return true;

                        }

                });
                popupMenu.show();
            }
        });

    }
}
