package com.supptic.spamguard;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.supptic.spamguard.network.SpamViewModel;

public class MainActivity extends AppCompatActivity {

    private EditText etTexte;
    private Button btnAnalyser;
    private ProgressBar progressBar;
    private TextView tvResultat;
    private TextView tvProbabilite;
    private TextView tvErreur;
    private SpamViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialisation des vues
        etTexte = findViewById(R.id.et_texte);
        btnAnalyser = findViewById(R.id.btn_analyser);
        progressBar = findViewById(R.id.progress_bar);
        tvResultat = findViewById(R.id.tv_resultat);
        tvProbabilite = findViewById(R.id.tv_probabilite);
        tvErreur = findViewById(R.id.tv_erreur);

        // Initialisation du ViewModel
        viewModel = new ViewModelProvider(this).get(SpamViewModel.class);

        // Observateurs
        viewModel.getResultat().observe(this, reponse -> {
            progressBar.setVisibility(View.GONE);
            tvResultat.setVisibility(View.VISIBLE);
            tvProbabilite.setVisibility(View.VISIBLE);

            if (reponse.isSpam()) {
                tvResultat.setText(getString(R.string.resultat_spam));
                tvResultat.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            } else {
                tvResultat.setText(getString(R.string.resultat_pas_spam));
                tvResultat.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            }

            tvProbabilite.setText(getString(R.string.probabilite, reponse.getProbabiliteSpam() * 100));

            String label = reponse.getLabel();
            if (!TextUtils.isEmpty(label)) {
                Toast.makeText(this, "Label : " + label, Toast.LENGTH_LONG).show();
            }
        });

        viewModel.getErreur().observe(this, erreur -> {
            progressBar.setVisibility(View.GONE);
            tvErreur.setVisibility(View.VISIBLE);
            tvErreur.setText(getString(R.string.message_erreur, erreur));
        });

        viewModel.getChargement().observe(this, enChargement -> {
            if (enChargement != null && enChargement) {
                progressBar.setVisibility(View.VISIBLE);
                tvResultat.setVisibility(View.GONE);
                tvProbabilite.setVisibility(View.GONE);
                tvErreur.setVisibility(View.GONE);
            }
        });

        // Clic sur le bouton analyser
        btnAnalyser.setOnClickListener(v -> {
            String texte = etTexte.getText().toString().trim();
            if (!TextUtils.isEmpty(texte)) {
                viewModel.analyser(texte);
            } else {
                etTexte.setError(getString(R.string.saisir_texte));
            }
        });
    }
}