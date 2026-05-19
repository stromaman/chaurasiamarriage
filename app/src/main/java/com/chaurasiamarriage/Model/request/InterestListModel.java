package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Requests;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class InterestListModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("send_list")
    @Expose
    private List<Requests> sendList = null;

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

    public List<Requests> getSendList() {
        return sendList;
    }

    public void setSendList(List<Requests> sendList) {
        this.sendList = sendList;
    }
}
