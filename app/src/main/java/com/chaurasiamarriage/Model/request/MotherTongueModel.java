package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MotherTongueModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("mothertongue_resp")
    @Expose
    private List<MothertongueResp> mothertongueResp = null;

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

    public List<MothertongueResp> getMothertongueResp() {
        return mothertongueResp;
    }

    public void setMothertongueResp(List<MothertongueResp> mothertongueResp) {
        this.mothertongueResp = mothertongueResp;
    }

    public class MothertongueResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("mothertonguecat_name")
        @Expose
        private String mothertonguecatName;
        @SerializedName("mothertongue_list")
        @Expose
        private List<Mothertongue> mothertongueList = null;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMothertonguecatName() {
            return mothertonguecatName;
        }

        public void setMothertonguecatName(String mothertonguecatName) {
            this.mothertonguecatName = mothertonguecatName;
        }

        public List<Mothertongue> getMothertongueList() {
            return mothertongueList;
        }

        public void setMothertongueList(List<Mothertongue> mothertongueList) {
            this.mothertongueList = mothertongueList;
        }

        public class Mothertongue {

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
}
