package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class VerifyOtpModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("otpmatch_response")
    @Expose
    private List<Object> otpmatchResponse = null;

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

    public List<Object> getOtpmatchResponse() {
        return otpmatchResponse;
    }

    public void setOtpmatchResponse(List<Object> otpmatchResponse) {
        this.otpmatchResponse = otpmatchResponse;
    }
}
