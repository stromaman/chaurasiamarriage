package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class InterestStatusModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("is_interest")
    @Expose
    private String isInterest;
    @SerializedName("is_accept")
    @Expose
    private String isAccept;
    @SerializedName("is_shortlist")
    @Expose
    private String isShortlist;

    public String getIsShortlist() {
        return isShortlist;
    }

    public void setIsShortlist(String isShortlist) {
        this.isShortlist = isShortlist;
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

    public String getIsInterest() {
        return isInterest;
    }

    public void setIsInterest(String isInterest) {
        this.isInterest = isInterest;
    }

    public String getIsAccept() {
        return isAccept;
    }

    public void setIsAccept(String isAccept) {
        this.isAccept = isAccept;
    }
}
