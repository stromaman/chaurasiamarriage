package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.MatchofthedayResp;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class DailyRecommendationModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("dailyrecommendation_resp")
    @Expose
    private List<MatchofthedayResp> dailyrecommendationResp = null;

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

    public List<MatchofthedayResp> getDailyrecommendationResp() {
        return dailyrecommendationResp;
    }

    public void setDailyrecommendationResp(List<MatchofthedayResp> dailyrecommendationResp) {
        this.dailyrecommendationResp = dailyrecommendationResp;
    }
}
