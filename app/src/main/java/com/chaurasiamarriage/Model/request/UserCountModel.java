package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UserCountModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("total_accept")
    @Expose
    private Integer totalAccept;
    @SerializedName("total_join")
    @Expose
    private Integer totalJoin;
    @SerializedName("percent")
    @Expose
    private String percent;
    @SerializedName("total_recomendation")
    @Expose
    private String totalRecomendation;

    public String getTotalRecomendation() {
        return totalRecomendation;
    }

    public void setTotalRecomendation(String totalRecomendation) {
        this.totalRecomendation = totalRecomendation;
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

    public Integer getTotalAccept() {
        return totalAccept;
    }

    public void setTotalAccept(Integer totalAccept) {
        this.totalAccept = totalAccept;
    }

    public Integer getTotalJoin() {
        return totalJoin;
    }

    public void setTotalJoin(Integer totalJoin) {
        this.totalJoin = totalJoin;
    }

    public String getPercent() {
        return percent;
    }

    public void setPercent(String percent) {
        this.percent = percent;
    }
}
