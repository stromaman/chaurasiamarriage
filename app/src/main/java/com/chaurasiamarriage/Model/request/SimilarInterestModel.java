package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Requests;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class SimilarInterestModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("similar_list")
    @Expose
    private List<Requests> similarList = null;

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

    public List<Requests> getSimilarList() {
        return similarList;
    }

    public void setSimilarList(List<Requests> similarList) {
        this.similarList = similarList;
    }
}
