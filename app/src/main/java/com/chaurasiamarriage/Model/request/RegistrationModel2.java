package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RegistrationModel2 {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("registerf2_resp")
    @Expose
    private Registerf2Resp registerf2Resp;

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

    public Registerf2Resp getRegisterf2Resp() {
        return registerf2Resp;
    }

    public void setRegisterf2Resp(Registerf2Resp registerf2Resp) {
        this.registerf2Resp = registerf2Resp;
    }

    public class Registerf2Resp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("high_edu_id")
        @Expose
        private String highEduId;
        @SerializedName("other_deg")
        @Expose
        private String otherDeg;
        @SerializedName("employeed_id")
        @Expose
        private String employeedId;
        @SerializedName("occupation_id")
        @Expose
        private String occupationId;
        @SerializedName("income_id")
        @Expose
        private String incomeId;
        @SerializedName("status")
        @Expose
        private String status;
        @SerializedName("added_on")
        @Expose
        private String addedOn;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getHighEduId() {
            return highEduId;
        }

        public void setHighEduId(String highEduId) {
            this.highEduId = highEduId;
        }

        public String getOtherDeg() {
            return otherDeg;
        }

        public void setOtherDeg(String otherDeg) {
            this.otherDeg = otherDeg;
        }

        public String getEmployeedId() {
            return employeedId;
        }

        public void setEmployeedId(String employeedId) {
            this.employeedId = employeedId;
        }

        public String getOccupationId() {
            return occupationId;
        }

        public void setOccupationId(String occupationId) {
            this.occupationId = occupationId;
        }

        public String getIncomeId() {
            return incomeId;
        }

        public void setIncomeId(String incomeId) {
            this.incomeId = incomeId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getAddedOn() {
            return addedOn;
        }

        public void setAddedOn(String addedOn) {
            this.addedOn = addedOn;
        }

    }
}
