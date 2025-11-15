package com.example.rezolvare_test_studocu;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListaInregistrari extends AppCompatActivity {

    ListView lvFacultati;
    ArrayList<String> facultati;
    ArrayAdapter<String> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_inregistrari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        lvFacultati=findViewById(R.id.listView);

        facultati= new ArrayList<>();
        facultati.add("CSIE");
        facultati.add("FMI");
        facultati.add("AC");
        facultati.add("FABIZ");
        facultati.add("BT");

        adapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, facultati);
        lvFacultati.setAdapter(adapter);
    }

    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item){
        int id=item.getItemId();

        if(id==R.id.adgInreg){
            Intent intent = new Intent(this, AdaugaInregistrare.class);
            startActivityForResult(intent, 100);
            return true;
        }
        else if(id==R.id.exit){
            finish();
            Toast.makeText(this,"Ati iesit din aplicatie.", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    protected void onActivityResult(int reqCode, int rez, Intent data){
        super.onActivityResult(reqCode,rez,data);

        if(reqCode==100 && rez == RESULT_OK){
            String denumire= data.getStringExtra("denumire");
            facultati.add(denumire);
            adapter.notifyDataSetChanged();
        }
    }
}