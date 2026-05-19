package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class QualificationModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("qualification_resp")
    @Expose
    private List<QualificationResp> qualificationResp = null;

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

    public List<QualificationResp> getQualificationResp() {
        return qualificationResp;
    }

    public void setQualificationResp(List<QualificationResp> qualificationResp) {
        this.qualificationResp = qualificationResp;
    }

    public class QualificationResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("qualificationcatg_name")
        @Expose
        private String qualificationcatgName;
        @SerializedName("qualification_list")
        @Expose
        private List<Qualification> qualificationList = null;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getQualificationcatgName() {
            return qualificationcatgName;
        }

        public void setQualificationcatgName(String qualificationcatgName) {
            this.qualificationcatgName = qualificationcatgName;
        }

        public List<Qualification> getQualificationList() {
            return qualificationList;
        }

        public void setQualificationList(List<Qualification> qualificationList) {
            this.qualificationList = qualificationList;
        }

        public class Qualification {

            @SerializedName("id")
            @Expose
            private String id;
            @SerializedName("qualification_name")
            @Expose
            private String qualificationName;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getQualificationName() {
                return qualificationName;
            }

            public void setQualificationName(String qualificationName) {
                this.qualificationName = qualificationName;
            }

        }

    }
}
