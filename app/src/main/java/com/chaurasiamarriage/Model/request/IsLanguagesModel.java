package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsLanguagesModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("language_resp")
    @Expose
    private List<LanguageResp> languageResp = null;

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

    public List<LanguageResp> getLanguageResp() {
        return languageResp;
    }

    public void setLanguageResp(List<LanguageResp> languageResp) {
        this.languageResp = languageResp;
    }

    public class LanguageResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("mtcat_id")
        @Expose
        private String mtcatId;
        @SerializedName("mothertongue_name")
        @Expose
        private String mothertongueName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMtcatId() {
            return mtcatId;
        }

        public void setMtcatId(String mtcatId) {
            this.mtcatId = mtcatId;
        }

        public String getMothertongueName() {
            return mothertongueName;
        }

        public void setMothertongueName(String mothertongueName) {
            this.mothertongueName = mothertongueName;
        }

    }
}
