package com.supptic.spamguard.network;

import com.google.gson.annotations.SerializedName;

public class ReponseAnalyse {

    @SerializedName("spam")
    private boolean spam;

    @SerializedName("label")
    private String label;

    @SerializedName("probabilite_spam")
    private double probabiliteSpam;

    public boolean isSpam() {
        return spam;
    }

    public String getLabel() {
        return label;
    }

    public double getProbabiliteSpam() {
        return probabiliteSpam;
    }
}
