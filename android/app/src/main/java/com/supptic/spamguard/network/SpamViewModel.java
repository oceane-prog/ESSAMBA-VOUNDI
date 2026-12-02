package com.supptic.spamguard.network;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SpamViewModel extends ViewModel {

    private final SpamRepository repository;
    private final MutableLiveData<ReponseAnalyse> resultat = new MutableLiveData<>();
    private final MutableLiveData<String> erreur = new MutableLiveData<>();
    private final MutableLiveData<Boolean> chargement = new MutableLiveData<>();

    public SpamViewModel() {
        this.repository = new SpamRepository();
    }

    public LiveData<ReponseAnalyse> getResultat() {
        return resultat;
    }

    public LiveData<String> getErreur() {
        return erreur;
    }

    public LiveData<Boolean> getChargement() {
        return chargement;
    }

    public void analyser(String texte) {
        if (texte == null || texte.trim().isEmpty()) {
            erreur.setValue("Veuillez saisir un texte à analyser");
            return;
        }

        chargement.setValue(true);
        erreur.setValue(null);
        resultat.setValue(null);

        repository.analyserTexte(texte, new SpamRepository.ResultCallback() {
            @Override
            public void onSuccess(ReponseAnalyse reponse) {
                resultat.setValue(reponse);
                chargement.setValue(false);
            }

            @Override
            public void onError(String message) {
                erreur.setValue(message);
                chargement.setValue(false);
            }
        });
    }
}