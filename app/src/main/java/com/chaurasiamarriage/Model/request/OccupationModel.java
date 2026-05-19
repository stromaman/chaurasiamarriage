package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OccupationModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("occupation_resp")
    @Expose
    private List<OccupationResp> occupationResp = null;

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

    public List<OccupationResp> getOccupationResp() {
        return occupationResp;
    }

    public void setOccupationResp(List<OccupationResp> occupationResp) {
        this.occupationResp = occupationResp;
    }

    public class OccupationResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("occupationcatg_name")
        @Expose
        private String occupationcatgName;
        @SerializedName("occupation_list")
        @Expose
        private List<Occupation> occupationList = null;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getOccupationcatgName() {
            return occupationcatgName;
        }

        public void setOccupationcatgName(String occupationcatgName) {
            this.occupationcatgName = occupationcatgName;
        }

        public List<Occupation> getOccupationList() {
            return occupationList;
        }

        public void setOccupationList(List<Occupation> occupationList) {
            this.occupationList = occupationList;
        }

        public class Occupation {

            @SerializedName("id")
            @Expose
            private String id;
            @SerializedName("occupationcatg_id")
            @Expose
            private String occupationcatgId;
            @SerializedName("occupation_name")
            @Expose
            private String occupationName;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getOccupationcatgId() {
                return occupationcatgId;
            }

            public void setOccupationcatgId(String occupationcatgId) {
                this.occupationcatgId = occupationcatgId;
            }

            public String getOccupationName() {
                return occupationName;
            }

            public void setOccupationName(String occupationName) {
                this.occupationName = occupationName;
            }

        }

    }
}
