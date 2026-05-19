package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GothraModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("gotralist_resp")
    @Expose
    private List<GotralistResp> gotralistResp = null;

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

    public List<GotralistResp> getGotralistResp() {
        return gotralistResp;
    }

    public void setGotralistResp(List<GotralistResp> gotralistResp) {
        this.gotralistResp = gotralistResp;
    }

    public class GotralistResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("gotra_name")
        @Expose
        private String gotraName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getGotraName() {
            return gotraName;
        }

        public void setGotraName(String gotraName) {
            this.gotraName = gotraName;
        }

    }
}
