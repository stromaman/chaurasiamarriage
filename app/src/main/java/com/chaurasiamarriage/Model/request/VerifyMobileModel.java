package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class VerifyMobileModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("registerf5_resp")
    @Expose
    private String registerf5Resp;

    public String getRegisterf5Resp() {
        return registerf5Resp;
    }

    public void setRegisterf5Resp(String registerf5Resp) {
        this.registerf5Resp = registerf5Resp;
    }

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



}
