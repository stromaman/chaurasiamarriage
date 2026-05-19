package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ChildNumberModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("childnolist_resp")
    @Expose
    private List<ChildnolistResp> childnolistResp = null;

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

    public List<ChildnolistResp> getChildnolistResp() {
        return childnolistResp;
    }

    public void setChildnolistResp(List<ChildnolistResp> childnolistResp) {
        this.childnolistResp = childnolistResp;
    }

    public class ChildnolistResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("childno_name")
        @Expose
        private String childnoName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getChildnoName() {
            return childnoName;
        }

        public void setChildnoName(String childnoName) {
            this.childnoName = childnoName;
        }

    }
}
