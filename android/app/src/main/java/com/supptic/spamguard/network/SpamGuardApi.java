package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface SpamGuardApi {

    @GET("/api/sante")
    Call<SanteReponse> getSante();

    @GET("/api/modele")
    Call<ModeleMetriques> getMetriquesModele();

    @POST("/api/analyser")
    Call<ReponseAnalyse> analyserTexte(@Body RequeteAnalyse requete);
}