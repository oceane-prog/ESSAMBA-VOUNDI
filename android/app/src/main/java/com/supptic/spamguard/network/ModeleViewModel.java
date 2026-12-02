package com.supptic.spamguard.network;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ModeleViewModel extends ViewModel {

    private final ModeleRepository repository;
    private final MutableLiveData<ModeleMetriques> metriques = new MutableLiveData<>();
    private final MutableLiveData<String> erreur = new MutableLiveData<>();
    private final MutableLiveData<Boolean> chargement = new MutableLiveData<>();

    public ModeleViewModel() {
        this.repository = new ModeleRepository();
    }

    public LiveData<ModeleMetriques> getMetriques() {
        return metriques;
    }

    public LiveData<String> getErreur() {
        return erreur;
    }

    public LiveData<Boolean> getChargement() {
        return chargement;
    }

    public void chargerMetriques() {
        chargement.setValue(true);
        erreur.setValue(null);
        metriques.setValue(null);

        repository.getMetriquesModele(new ModeleRepository.ResultCallback() {
            @Override
            public void onSuccess(ModeleMetriques metriques) {
                ModeleViewModel.this.metriques.setValue(metriques);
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