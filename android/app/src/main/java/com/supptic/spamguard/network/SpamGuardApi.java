package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.http.GET;

public interface SpamGuardApi {

    @GET("/api/sante")
    Call<SanteReponse> getSante();

    @GET("/api/modele")
    Call<ModeleMetriques> getMetriquesModele();
}