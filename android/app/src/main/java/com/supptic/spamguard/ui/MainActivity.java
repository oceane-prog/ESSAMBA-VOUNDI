package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.supptic.spamguard.R;
import com.supptic.spamguard.data.HistoriqueRepository;
import com.supptic.spamguard.model.AnalyseSms;
import com.supptic.spamguard.network.SpamViewModel;
import com.supptic.spamguard.viewmodel.HistoriqueViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etTexte;
    private Button btnAnalyser;
    private ProgressBar progressBar;
    private TextView tvResultat;
    private TextView tvProbabilite;
    private TextView tvErreur;

    private TextView tvHistoriqueTitle;
    private Button btnEffacerHistorique;
    private TextView texteVide;
    private LinearLayout listeHistorique;

    private SpamViewModel spamViewModel;
    private HistoriqueViewModel historiqueViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (vue, marges) -> {
            Insets barresSysteme = marges.getInsets(WindowInsetsCompat.Type.systemBars());
            vue.setPadding(barresSysteme.left, barresSysteme.top, barresSysteme.right, barresSysteme.bottom);
            return marges;
        });

        // Initialisation des vues d'analyse
        etTexte = findViewById(R.id.et_texte);
        btnAnalyser = findViewById(R.id.btn_analyser);
        progressBar = findViewById(R.id.progress_bar);
        tvResultat = findViewById(R.id.tv_resultat);
        tvProbabilite = findViewById(R.id.tv_probabilite);
        tvErreur = findViewById(R.id.tv_erreur);

        // Initialisation des vues d'historique
        tvHistoriqueTitle = findViewById(R.id.tv_historique_title);
        btnEffacerHistorique = findViewById(R.id.btn_effacer_historique);
        texteVide = findViewById(R.id.texte_vide);
        listeHistorique = findViewById(R.id.liste_historique);

        // Initialisation des ViewModels
        spamViewModel = new ViewModelProvider(this).get(SpamViewModel.class);
        historiqueViewModel = new ViewModelProvider(this).get(HistoriqueViewModel.class);

        // Observateurs d'analyse
        spamViewModel.getResultat().observe(this, reponse -> {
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

        spamViewModel.getErreur().observe(this, erreur -> {
            progressBar.setVisibility(View.GONE);
            tvErreur.setVisibility(View.VISIBLE);
            tvErreur.setText(getString(R.string.message_erreur, erreur));
        });

        spamViewModel.getChargement().observe(this, enChargement -> {
            if (enChargement != null && enChargement) {
                progressBar.setVisibility(View.VISIBLE);
                tvResultat.setVisibility(View.GONE);
                tvProbabilite.setVisibility(View.GONE);
                tvErreur.setVisibility(View.GONE);
            }
        });

        // Observateurs d'historique
        historiqueViewModel.getHistorique().observe(this, analyses -> {
            listeHistorique.removeAllViews();

            boolean historiqueVide = analyses == null || analyses.isEmpty();
            texteVide.setVisibility(historiqueVide ? View.VISIBLE : View.GONE);
            tvHistoriqueTitle.setVisibility(View.VISIBLE);
            btnEffacerHistorique.setVisibility(View.VISIBLE);

            if (historiqueVide) {
                return;
            }

            for (AnalyseSms analyse : analyses) {
                TextView element = new TextView(this);

                String date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                        .format(new Date(analyse.getDateAnalyse()));

                String probabilite = String.format(Locale.getDefault(), "%.1f%%", analyse.getProbabiliteSpam() * 100);

                element.setText(analyse.getLabel().toUpperCase(Locale.getDefault())
                        + " — " + date
                        + "\nProbabilité de spam : " + probabilite
                        + "\nMessage : " + analyse.getTexte());

                element.setTextSize(16);
                element.setPadding(16, 16, 16, 16);
                listeHistorique.addView(element);
            }
        });

        // Clic sur le bouton analyser
        btnAnalyser.setOnClickListener(v -> {
            String texte = etTexte.getText().toString().trim();
            if (!TextUtils.isEmpty(texte)) {
                spamViewModel.analyser(texte);
            } else {
                etTexte.setError(getString(R.string.saisir_texte));
            }
        });

        // Clic sur effacer l'historique
        btnEffacerHistorique.setOnClickListener(v -> {
            historiqueViewModel.supprimerHistorique();
        });
    }
}