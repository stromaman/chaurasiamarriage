package com.chaurasiamarriage.Model.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Manglikoption {
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("manglikoption_name")
    @Expose
    private String manglikoptionName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getManglikoptionName() {
        return manglikoptionName;
    }

    public void setManglikoptionName(String manglikoptionName) {
        this.manglikoptionName = manglikoptionName;
    }
}
