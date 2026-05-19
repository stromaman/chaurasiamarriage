package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Area;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;



import java.util.List;

public class AreaRequestModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("state_list")
    @Expose
    private List<Area> stateList = null;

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

    public List<Area> getStateList() {
        return stateList;
    }

    public void setStateList(List<Area> stateList) {
        this.stateList = stateList;
    }
}
