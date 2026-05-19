package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Requests;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class InterestReceivedListModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("received_list")
    @Expose
    private List<Requests> receivedList = null;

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

    public List<Requests> getReceivedList() {
        return receivedList;
    }

    public void setReceivedList(List<Requests> receivedList) {
        this.receivedList = receivedList;
    }
}
