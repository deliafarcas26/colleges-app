package com.example.rezolvare_test_studocu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaInregistrare extends AppCompatActivity {
    TextView etDenumire,etNrSali,etRating,etNrSpecializari;
    CheckBox cbDeschisa;
    Button btnAdaugaInreg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_inregistrare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etDenumire=findViewById(R.id.etNume);
        etNrSali=findViewById(R.id.etNrSali);
        etRating=findViewById(R.id.etRating);
        etNrSpecializari=findViewById(R.id.etNrSpecializari);
        cbDeschisa=findViewById(R.id.cbDeschisa);
        btnAdaugaInreg=findViewById(R.id.btnAddFacultate);

        btnAdaugaInreg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String denumire = etDenumire.getText().toString().trim();
                String nrSali = etNrSali.getText().toString().trim();
                String rating = etRating.getText().toString().trim();
                String nrSpecializari = etNrSpecializari.getText().toString().trim();

                try{
                    float ratingFloat= Float.parseFloat(rating);
                    if(ratingFloat<0.0f || ratingFloat>5.0f) {
                        etRating.setError("Rating ul trebuie sa fie intre 0 si 5!");
                        finish();
                    }
                }catch(NumberFormatException e){
                    etRating.setError("Format invalid.");
                }

                if(denumire.isEmpty() || nrSali.isEmpty() || rating.isEmpty() || nrSpecializari.isEmpty()){
                    Toast.makeText(AdaugaInregistrare.this, "Nu ati completat toate campurile!", Toast.LENGTH_LONG).show();
                }
                else{
                    Intent intent=new Intent();
                    intent.putExtra("denumire", denumire);
                    setResult(RESULT_OK, intent);
                    finish();
                }
            }
        });
    }
}