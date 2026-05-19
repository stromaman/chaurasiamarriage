package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MaritalStatusModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("maritalstatus_resp")
    @Expose
    private List<MaritalstatusResp> maritalstatusResp = null;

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

    public List<MaritalstatusResp> getMaritalstatusResp() {
        return maritalstatusResp;
    }

    public void setMaritalstatusResp(List<MaritalstatusResp> maritalstatusResp) {
        this.maritalstatusResp = maritalstatusResp;
    }

    public class MaritalstatusResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("maritalstatus_name")
        @Expose
        private String maritalstatusName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMaritalstatusName() {
            return maritalstatusName;
        }

        public void setMaritalstatusName(String maritalstatusName) {
            this.maritalstatusName = maritalstatusName;
        }

    }
}
