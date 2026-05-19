package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FamilyValuesModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("familyvalueopt_resp")
    @Expose
    private List<FamilyvalueoptResp> familyvalueoptResp = null;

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

    public List<FamilyvalueoptResp> getFamilyvalueoptResp() {
        return familyvalueoptResp;
    }

    public void setFamilyvalueoptResp(List<FamilyvalueoptResp> familyvalueoptResp) {
        this.familyvalueoptResp = familyvalueoptResp;
    }

    public class FamilyvalueoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("familyvalue_name")
        @Expose
        private String familyvalueName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFamilyvalueName() {
            return familyvalueName;
        }

        public void setFamilyvalueName(String familyvalueName) {
            this.familyvalueName = familyvalueName;
        }

    }
}
