package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsSportsModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("sportopt_resp")
    @Expose
    private List<SportoptResp> sportoptResp = null;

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

    public List<SportoptResp> getSportoptResp() {
        return sportoptResp;
    }

    public void setSportoptResp(List<SportoptResp> sportoptResp) {
        this.sportoptResp = sportoptResp;
    }
    public class SportoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("sport_name")
        @Expose
        private String sportName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getSportName() {
            return sportName;
        }

        public void setSportName(String sportName) {
            this.sportName = sportName;
        }

    }
}
