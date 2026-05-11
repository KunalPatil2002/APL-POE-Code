package com.example.a17contextmenu;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView txtMenu;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMenu = findViewById(R.id.txtMenu);
        registerForContextMenu(txtMenu);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Select Options");

        menu.add(0,1,0,"Edit");
        menu.add(0,2,0,"Delete");
        menu.add(0,3,0,"Share");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if(item.getItemId()==1){
            Toast.makeText(this, "Edit is Selected", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId()==2) {
            Toast.makeText(this, "Delete is Selected", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(this, "Share is Selected", Toast.LENGTH_SHORT).show();
        }
        return true;
    }
}