package com.example.conversion;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.*;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText monnaie;
    RadioButton radioButton01, radioButton02;
    Button buttonConversion;
    TextView resultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        monnaie = findViewById(R.id.monnaie);
        radioButton01 = findViewById(R.id.radioButton01);
        radioButton02 = findViewById(R.id.radioButton02);
        buttonConversion = findViewById(R.id.buttonConversion);
        resultat = findViewById(R.id.resultat);

        buttonConversion.setOnClickListener(v -> convertir(v));



    }

    public void convertir(View v) {
        String montantStr = monnaie.getText().toString();

        if (montantStr.isEmpty()) {
            Snackbar.make(v, "Veuillez saisir un montant !", Snackbar.LENGTH_SHORT).show();
        } else {
            double montant = Double.parseDouble(montantStr);
            double resultatConv;

            if (radioButton01.isChecked()) {
                resultatConv = montant * 3.24;
                resultat.setText("Résultat : " + resultatConv + " DT");
            } else if (radioButton02.isChecked()) {
                resultatConv = montant * 0.31;
                resultat.setText("Résultat : " + resultatConv + " €");
            } else {
                Snackbar.make(v, "Choisissez une conversion", Snackbar.LENGTH_SHORT).show();
            }
        }
    }




}
