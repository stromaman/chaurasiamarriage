package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FamilyDetailsModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("familydetail_resp")
    @Expose
    private FamilydetailResp familydetailResp;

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

    public FamilydetailResp getFamilydetailResp() {
        return familydetailResp;
    }

    public void setFamilydetailResp(FamilydetailResp familydetailResp) {
        this.familydetailResp = familydetailResp;
    }

    public class FamilydetailResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("family_type")
        @Expose
        private String familyType;
        @SerializedName("family_value")
        @Expose
        private String familyValue;
        @SerializedName("family_income")
        @Expose
        private String familyIncome;
        @SerializedName("father_occupation")
        @Expose
        private String fatherOccupation;
        @SerializedName("mother_occupation")
        @Expose
        private String motherOccupation;
        @SerializedName("brother_occupation")
        @Expose
        private String brotherOccupation;
        @SerializedName("sister_occupation")
        @Expose
        private String sisterOccupation;
        @SerializedName("gothra")
        @Expose
        private String gothra;
        @SerializedName("family_status")
        @Expose
        private String familyStatus;
        @SerializedName("total_brother")
        @Expose
        private String totalBrother;
        @SerializedName("total_sister")
        @Expose
        private String totalSister;
        @SerializedName("brother_married")
        @Expose
        private String brotherMarried;
        @SerializedName("sister_married")
        @Expose
        private String sisterMarried;
        @SerializedName("country")
        @Expose
        private String country;
        @SerializedName("state")
        @Expose
        private String state;
        @SerializedName("city")
        @Expose
        private String city;
        @SerializedName("gotra")
        @Expose
        private String gotra;
        @SerializedName("added_on")
        @Expose
        private String addedOn;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFamilyType() {
            return familyType;
        }

        public void setFamilyType(String familyType) {
            this.familyType = familyType;
        }

        public String getFamilyValue() {
            return familyValue;
        }

        public void setFamilyValue(String familyValue) {
            this.familyValue = familyValue;
        }

        public String getFamilyIncome() {
            return familyIncome;
        }

        public void setFamilyIncome(String familyIncome) {
            this.familyIncome = familyIncome;
        }

        public String getFatherOccupation() {
            return fatherOccupation;
        }

        public void setFatherOccupation(String fatherOccupation) {
            this.fatherOccupation = fatherOccupation;
        }

        public String getMotherOccupation() {
            return motherOccupation;
        }

        public void setMotherOccupation(String motherOccupation) {
            this.motherOccupation = motherOccupation;
        }

        public String getBrotherOccupation() {
            return brotherOccupation;
        }

        public void setBrotherOccupation(String brotherOccupation) {
            this.brotherOccupation = brotherOccupation;
        }

        public String getSisterOccupation() {
            return sisterOccupation;
        }

        public void setSisterOccupation(String sisterOccupation) {
            this.sisterOccupation = sisterOccupation;
        }

        public String getGothra() {
            return gothra;
        }

        public void setGothra(String gothra) {
            this.gothra = gothra;
        }

        public String getFamilyStatus() {
            return familyStatus;
        }

        public void setFamilyStatus(String familyStatus) {
            this.familyStatus = familyStatus;
        }

        public String getTotalBrother() {
            return totalBrother;
        }

        public void setTotalBrother(String totalBrother) {
            this.totalBrother = totalBrother;
        }

        public String getTotalSister() {
            return totalSister;
        }

        public void setTotalSister(String totalSister) {
            this.totalSister = totalSister;
        }

        public String getBrotherMarried() {
            return brotherMarried;
        }

        public void setBrotherMarried(String brotherMarried) {
            this.brotherMarried = brotherMarried;
        }

        public String getSisterMarried() {
            return sisterMarried;
        }

        public void setSisterMarried(String sisterMarried) {
            this.sisterMarried = sisterMarried;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getGotra() {
            return gotra;
        }

        public void setGotra(String gotra) {
            this.gotra = gotra;
        }

        public String getAddedOn() {
            return addedOn;
        }

        public void setAddedOn(String addedOn) {
            this.addedOn = addedOn;
        }

    }
}
