package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsDressStyleModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("dressstyleopt_resp")
    @Expose
    private List<DressstyleoptResp> dressstyleoptResp = null;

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

    public List<DressstyleoptResp> getDressstyleoptResp() {
        return dressstyleoptResp;
    }

    public void setDressstyleoptResp(List<DressstyleoptResp> dressstyleoptResp) {
        this.dressstyleoptResp = dressstyleoptResp;
    }
    public class DressstyleoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("dstyle_name")
        @Expose
        private String dstyleName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getDstyleName() {
            return dstyleName;
        }

        public void setDstyleName(String dstyleName) {
            this.dstyleName = dstyleName;
        }

    }
}
