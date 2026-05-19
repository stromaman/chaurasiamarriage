package com.chaurasiamarriage.Model.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Jammat {
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("jammat_name")
    @Expose
    private String jammatName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getJammatName() {
        return jammatName;
    }

    public void setJammatName(String jammatName) {
        this.jammatName = jammatName;
    }
}
