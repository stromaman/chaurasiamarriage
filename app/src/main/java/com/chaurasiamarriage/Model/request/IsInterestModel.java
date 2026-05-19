package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsInterestModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("interestopt_resp")
    @Expose
    private List<InterestoptResp> interestoptResp = null;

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

    public List<InterestoptResp> getInterestoptResp() {
        return interestoptResp;
    }

    public void setInterestoptResp(List<InterestoptResp> interestoptResp) {
        this.interestoptResp = interestoptResp;
    }
    public class InterestoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("interest_name")
        @Expose
        private String interestName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getInterestName() {
            return interestName;
        }

        public void setInterestName(String interestName) {
            this.interestName = interestName;
        }

    }
}
