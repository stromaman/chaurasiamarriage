package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsHobbiesModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("hobbiesopt_resp")
    @Expose
    private List<HobbiesoptResp> hobbiesoptResp = null;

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

    public List<HobbiesoptResp> getHobbiesoptResp() {
        return hobbiesoptResp;
    }

    public void setHobbiesoptResp(List<HobbiesoptResp> hobbiesoptResp) {
        this.hobbiesoptResp = hobbiesoptResp;
    }
    public class HobbiesoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("hobbies_name")
        @Expose
        private String hobbiesName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getHobbiesName() {
            return hobbiesName;
        }

        public void setHobbiesName(String hobbiesName) {
            this.hobbiesName = hobbiesName;
        }

    }
}
