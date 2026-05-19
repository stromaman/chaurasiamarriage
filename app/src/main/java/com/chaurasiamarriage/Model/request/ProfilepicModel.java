package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ProfilepicModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("profilepic_res")
    @Expose
    private String profilepicRes;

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

    public String getProfilepicRes() {
        return profilepicRes;
    }

    public void setProfilepicRes(String profilepicRes) {
        this.profilepicRes = profilepicRes;
    }
}
