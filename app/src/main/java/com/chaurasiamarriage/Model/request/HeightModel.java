package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class HeightModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("hightlist_resp")
    @Expose
    private List<HightlistResp> hightlistResp = null;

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

    public List<HightlistResp> getHightlistResp() {
        return hightlistResp;
    }

    public void setHightlistResp(List<HightlistResp> hightlistResp) {
        this.hightlistResp = hightlistResp;
    }

    public class HightlistResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("height")
        @Expose
        private String height;

        @SerializedName("hight_value")
        @Expose
        private String hightValue;

        public String getHightValue() {
            return hightValue;
        }

        public void setHightValue(String hightValue) {
            this.hightValue = hightValue;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getHeight() {
            return height;
        }

        public void setHeight(String height) {
            this.height = height;
        }

    }
}
