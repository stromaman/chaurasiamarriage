package com.chaurasiamarriage.Model.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Horoscopeoption {
    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("horoscopeoption_name")
    @Expose
    private String horoscopeoptionName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getHoroscopeoptionName() {
        return horoscopeoptionName;
    }

    public void setHoroscopeoptionName(String horoscopeoptionName) {
        this.horoscopeoptionName = horoscopeoptionName;
    }
}
