package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.supptic.spamguard.R;
import com.supptic.spamguard.network.ModeleViewModel;

public class ModeleActivity extends AppCompatActivity {

    private TextView tvAlgorithme;
    private TextView tvExactitude;
    private TextView tvPrecision;
    private TextView tvRappel;
    private TextView tvF1;
    private TextView tvNbEntrainement;
    private TextView tvNbTest;
    private TextView tvDateEntrainement;
    private TextView tvErreur;
    private ProgressBar progressBar;

    private ModeleViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_modele);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvAlgorithme = findViewById(R.id.tv_algorithme);
        tvExactitude = findViewById(R.id.tv_exactitude);
        tvPrecision = findViewById(R.id.tv_precision);
        tvRappel = findViewById(R.id.tv_rappel);
        tvF1 = findViewById(R.id.tv_f1);
        tvNbEntrainement = findViewById(R.id.tv_nb_entrainement);
        tvNbTest = findViewById(R.id.tv_nb_test);
        tvDateEntrainement = findViewById(R.id.tv_date_entrainement);
        tvErreur = findViewById(R.id.tv_erreur);
        progressBar = findViewById(R.id.progress_bar);

        viewModel = new ViewModelProvider(this).get(ModeleViewModel.class);

        viewModel.getMetriques().observe(this, metriques -> {
            progressBar.setVisibility(View.GONE);
            tvAlgorithme.setVisibility(View.VISIBLE);
            tvExactitude.setVisibility(View.VISIBLE);
            tvPrecision.setVisibility(View.VISIBLE);
            tvRappel.setVisibility(View.VISIBLE);
            tvF1.setVisibility(View.VISIBLE);
            tvNbEntrainement.setVisibility(View.VISIBLE);
            tvNbTest.setVisibility(View.VISIBLE);
            tvDateEntrainement.setVisibility(View.VISIBLE);

            tvAlgorithme.setText(metriques.getAlgorithme());
            tvExactitude.setText(getString(R.string.valeur_pourcentage, metriques.getExactitude() * 100));
            tvPrecision.setText(getString(R.string.valeur_pourcentage, metriques.getPrecisionSpam() * 100));
            tvRappel.setText(getString(R.string.valeur_pourcentage, metriques.getRappelSpam() * 100));
            tvF1.setText(getString(R.string.valeur_pourcentage, metriques.getF1Spam() * 100));
            tvNbEntrainement.setText(String.valueOf(metriques.getNbEntrainement()));
            tvNbTest.setText(String.valueOf(metriques.getNbTest()));
            tvDateEntrainement.setText(metriques.getDateEntrainement());
        });

        viewModel.getErreur().observe(this, erreur -> {
            progressBar.setVisibility(View.GONE);
            tvErreur.setVisibility(View.VISIBLE);
            tvErreur.setText(getString(R.string.message_erreur, erreur));
        });

        viewModel.getChargement().observe(this, enChargement -> {
            if (enChargement != null && enChargement) {
                progressBar.setVisibility(View.VISIBLE);
                tvAlgorithme.setVisibility(View.GONE);
                tvExactitude.setVisibility(View.GONE);
                tvPrecision.setVisibility(View.GONE);
                tvRappel.setVisibility(View.GONE);
                tvF1.setVisibility(View.GONE);
                tvNbEntrainement.setVisibility(View.GONE);
                tvNbTest.setVisibility(View.GONE);
                tvDateEntrainement.setVisibility(View.GONE);
                tvErreur.setVisibility(View.GONE);
            }
        });

        viewModel.chargerMetriques();
    }
}