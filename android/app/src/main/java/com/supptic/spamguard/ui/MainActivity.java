package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.supptic.spamguard.R;
import com.supptic.spamguard.model.AnalyseSms;
import com.supptic.spamguard.viewmodel.HistoriqueViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (vue, marges) -> {
                    Insets barresSysteme =
                            marges.getInsets(WindowInsetsCompat.Type.systemBars());

                    vue.setPadding(
                            barresSysteme.left,
                            barresSysteme.top,
                            barresSysteme.right,
                            barresSysteme.bottom
                    );

                    return marges;
                }
        );

        HistoriqueViewModel viewModel =
                new ViewModelProvider(this).get(HistoriqueViewModel.class);

        LinearLayout liste = findViewById(R.id.listeHistorique);
        TextView messageVide = findViewById(R.id.texteVide);

        viewModel.getHistorique().observe(this, analyses -> {
            liste.removeAllViews();

            boolean historiqueVide = analyses == null || analyses.isEmpty();
            messageVide.setVisibility(
                    historiqueVide ? View.VISIBLE : View.GONE
            );

            if (historiqueVide) {
                return;
            }

            for (AnalyseSms analyse : analyses) {
                TextView element = new TextView(this);

                String date = new SimpleDateFormat(
                        "dd/MM/yyyy HH:mm",
                        Locale.getDefault()
                ).format(new Date(analyse.getDateAnalyse()));

                String probabilite = String.format(
                        Locale.getDefault(),
                        "%.1f%%",
                        analyse.getProbabiliteSpam() * 100
                );

                element.setText(
                        analyse.getLabel().toUpperCase(Locale.getDefault())
                                + " — " + date
                                + "\nProbabilité de spam : " + probabilite
                                + "\nMessage : " + analyse.getTexte()
                );

                element.setTextSize(16);
                element.setPadding(16, 16, 16, 16);
                liste.addView(element);
            }
        });

        findViewById(R.id.btnEffacerHistorique).setOnClickListener(v -> {
            viewModel.supprimerHistorique();
        });
    }
}