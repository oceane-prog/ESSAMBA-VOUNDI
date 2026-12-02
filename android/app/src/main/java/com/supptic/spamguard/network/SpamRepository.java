package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SpamRepository {

    private final SpamGuardApi api;

    public SpamRepository() {
        this.api = RetrofitClient.getInstance().getApi();
    }

    public void analyserTexte(String texte, ResultCallback callback) {
        RequeteAnalyse requete = new RequeteAnalyse(texte);
        Call<ReponseAnalyse> call = api.analyserTexte(requete);

        call.enqueue(new Callback<ReponseAnalyse>() {
            @Override
            public void onResponse(Call<ReponseAnalyse> call, Response<ReponseAnalyse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erreur serveur : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ReponseAnalyse> call, Throwable t) {
                callback.onError("Échec de la requête : " + t.getMessage());
            }
        });
    }

    public interface ResultCallback {
        void onSuccess(ReponseAnalyse reponse);
        void onError(String message);
    }
}