package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class EmployedInListModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("employedin_resp")
    @Expose
    private List<EmployedinResp> employedinResp = null;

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

    public List<EmployedinResp> getEmployedinResp() {
        return employedinResp;
    }

    public void setEmployedinResp(List<EmployedinResp> employedinResp) {
        this.employedinResp = employedinResp;
    }

    public class EmployedinResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("employedcatg_name")
        @Expose
        private String employedcatgName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getEmployedcatgName() {
            return employedcatgName;
        }

        public void setEmployedcatgName(String employedcatgName) {
            this.employedcatgName = employedcatgName;
        }

    }
}
