package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CompteurViewModel monViewModel;

    private TextView affichageCompteur;
    private Button boutonAjouter, boutonSoustraire, boutonRemettre, boutonThread;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        affichageCompteur = findViewById(R.id.affichageCompteur);
        boutonAjouter     = findViewById(R.id.boutonAjouter);
        boutonSoustraire  = findViewById(R.id.boutonSoustraire);
        boutonRemettre    = findViewById(R.id.boutonRemettre);
        boutonThread      = findViewById(R.id.boutonThread);

        monViewModel = new ViewModelProvider(this).get(CompteurViewModel.class);

        monViewModel.getCompteur().observe(this, nouvelleValeur -> {
            affichageCompteur.setText(String.valueOf(nouvelleValeur));
        });

        boutonAjouter.setOnClickListener(v -> monViewModel.ajouter());
        boutonSoustraire.setOnClickListener(v -> monViewModel.soustraire());
        boutonRemettre.setOnClickListener(v -> monViewModel.remettreAZero());
        boutonThread.setOnClickListener(v -> monViewModel.ajouterDepuisThread());
    }
}