package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FamilyStatusModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("familystatusopt_resp")
    @Expose
    private List<FamilystatusoptResp> familystatusoptResp = null;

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

    public List<FamilystatusoptResp> getFamilystatusoptResp() {
        return familystatusoptResp;
    }

    public void setFamilystatusoptResp(List<FamilystatusoptResp> familystatusoptResp) {
        this.familystatusoptResp = familystatusoptResp;
    }

    public class FamilystatusoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("familystatus_name")
        @Expose
        private String familystatusName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFamilystatusName() {
            return familystatusName;
        }

        public void setFamilystatusName(String familystatusName) {
            this.familystatusName = familystatusName;
        }

    }
}
