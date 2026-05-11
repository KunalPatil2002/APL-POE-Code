package com.example.a16optionmenu;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){

        menu.add(0,1,0,"Settings");
        menu.add(0,2,0,"Profile");
        menu.add(0,3,0,"LogOut");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if(item.getItemId()==1){
            Toast.makeText(this, "Setting is Selected", Toast.LENGTH_SHORT).show();
        }
        else if(item.getItemId()==2){
            Toast.makeText(this, "Profile is Selected", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(this, "LogOut is Selected", Toast.LENGTH_SHORT).show();
        }
        return true;
    }
}
