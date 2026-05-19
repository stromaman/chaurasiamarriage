package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FamilyTypeModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("familytypeopt_resp")
    @Expose
    private List<FamilytypeoptResp> familytypeoptResp = null;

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

    public List<FamilytypeoptResp> getFamilytypeoptResp() {
        return familytypeoptResp;
    }

    public void setFamilytypeoptResp(List<FamilytypeoptResp> familytypeoptResp) {
        this.familytypeoptResp = familytypeoptResp;
    }
    public class FamilytypeoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("familytype_name")
        @Expose
        private String familytypeName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFamilytypeName() {
            return familytypeName;
        }

        public void setFamilytypeName(String familytypeName) {
            this.familytypeName = familytypeName;
        }

    }
}
