package com.supptic.spamguard.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface SpamGuardApi {

    @POST("/api/analyser")
    Call<ReponseAnalyse> analyserTexte(@Body RequeteAnalyse requete);
}