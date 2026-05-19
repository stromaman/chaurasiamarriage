package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.State;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;



import java.util.List;

public class StateRequest {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("state_list")
    @Expose
    private List<State> stateList = null;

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

    public List<State> getStateList() {
        return stateList;
    }

    public void setStateList(List<State> stateList) {
        this.stateList = stateList;
    }
}
