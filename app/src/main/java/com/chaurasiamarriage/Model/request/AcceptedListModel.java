package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Requests;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class AcceptedListModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("accept_list")
    @Expose
    private List<Requests> acceptList = null;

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

    public List<Requests> getAcceptList() {
        return acceptList;
    }

    public void setAcceptList(List<Requests> acceptList) {
        this.acceptList = acceptList;
    }
}
