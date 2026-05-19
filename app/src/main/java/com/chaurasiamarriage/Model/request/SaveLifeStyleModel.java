package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class SaveLifeStyleModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("lifestyle_resp")
    @Expose
    private String lifestyleResp;

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLifestyleResp() {
        return lifestyleResp;
    }

    public void setLifestyleResp(String lifestyleResp) {
        this.lifestyleResp = lifestyleResp;
    }
}
