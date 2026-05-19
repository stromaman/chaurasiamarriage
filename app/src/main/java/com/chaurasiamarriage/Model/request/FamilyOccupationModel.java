package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FamilyOccupationModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("familyoccup_resp")
    @Expose
    private List<FamilyoccupResp> familyoccupResp = null;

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

    public List<FamilyoccupResp> getFamilyoccupResp() {
        return familyoccupResp;
    }

    public void setFamilyoccupResp(List<FamilyoccupResp> familyoccupResp) {
        this.familyoccupResp = familyoccupResp;
    }

    public class FamilyoccupResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("familyoccupation_name")
        @Expose
        private String familyoccupationName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFamilyoccupationName() {
            return familyoccupationName;
        }

        public void setFamilyoccupationName(String familyoccupationName) {
            this.familyoccupationName = familyoccupationName;
        }

    }
}
