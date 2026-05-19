package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsCuisineModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("cuisineopt_resp")
    @Expose
    private List<CuisineoptResp> cuisineoptResp = null;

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

    public List<CuisineoptResp> getCuisineoptResp() {
        return cuisineoptResp;
    }

    public void setCuisineoptResp(List<CuisineoptResp> cuisineoptResp) {
        this.cuisineoptResp = cuisineoptResp;
    }
    public class CuisineoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("cuisine_name")
        @Expose
        private String cuisineName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getCuisineName() {
            return cuisineName;
        }

        public void setCuisineName(String cuisineName) {
            this.cuisineName = cuisineName;
        }

    }
}
