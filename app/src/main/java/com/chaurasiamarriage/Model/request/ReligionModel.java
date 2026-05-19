package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ReligionModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("religion_resp")
    @Expose
    private List<ReligionResp> religionResp = null;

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

    public List<ReligionResp> getReligionResp() {
        return religionResp;
    }

    public void setReligionResp(List<ReligionResp> religionResp) {
        this.religionResp = religionResp;
    }

    public class ReligionResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("religion_name")
        @Expose
        private String religionName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getReligionName() {
            return religionName;
        }

        public void setReligionName(String religionName) {
            this.religionName = religionName;
        }

    }
}
