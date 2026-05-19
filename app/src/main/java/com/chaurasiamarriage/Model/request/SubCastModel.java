package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SubCastModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("subcaste_list")
    @Expose
    private List<Subcaste> subcasteList = null;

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

    public List<Subcaste> getSubcasteList() {
        return subcasteList;
    }

    public void setSubcasteList(List<Subcaste> subcasteList) {
        this.subcasteList = subcasteList;
    }

    public class Subcaste {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("subcaste_name")
        @Expose
        private String subcasteName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getSubcasteName() {
            return subcasteName;
        }

        public void setSubcasteName(String subcasteName) {
            this.subcasteName = subcasteName;
        }

    }
}
