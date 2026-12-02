package com.supptic.spamguard.network;

import com.google.gson.annotations.SerializedName;

public class ReponseAnalyse {

    @SerializedName("est_spam")
    private boolean estSpam;

    @SerializedName("probabilite_spam")
    private double probabiliteSpam;

    @SerializedName("message")
    private String message;

    public boolean isEstSpam() {
        return estSpam;
    }

    public double getProbabiliteSpam() {
        return probabiliteSpam;
    }

    public String getMessage() {
        return message;
    }
}
