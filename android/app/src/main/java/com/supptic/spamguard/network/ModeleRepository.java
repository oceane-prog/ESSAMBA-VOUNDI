package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ModeleRepository {

    private final SpamGuardApi api;

    public ModeleRepository() {
        this.api = RetrofitClient.getInstance().getApi();
    }

    public void getMetriquesModele(ResultCallback callback) {
        Call<ModeleMetriques> call = api.getMetriquesModele();

        call.enqueue(new Callback<ModeleMetriques>() {
            @Override
            public void onResponse(Call<ModeleMetriques> call, Response<ModeleMetriques> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erreur serveur : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ModeleMetriques> call, Throwable t) {
                callback.onError("Échec de la requête : " + t.getMessage());
            }
        });
    }

    public interface ResultCallback {
        void onSuccess(ModeleMetriques metriques);
        void onError(String message);
    }
}