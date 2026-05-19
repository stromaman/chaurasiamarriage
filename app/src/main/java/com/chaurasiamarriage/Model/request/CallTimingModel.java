package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CallTimingModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("calltiming_resp")
    @Expose
    private String calltimingResp;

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

    public String getCalltimingResp() {
        return calltimingResp;
    }

    public void setCalltimingResp(String calltimingResp) {
        this.calltimingResp = calltimingResp;
    }
}
