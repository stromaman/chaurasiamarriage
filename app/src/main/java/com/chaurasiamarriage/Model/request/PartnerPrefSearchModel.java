package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PartnerPrefSearchModel {

    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("searched_resp")
    @Expose
    private List<SearchedResp> searchedResp = null;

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

    public List<SearchedResp> getSearchedResp() {
        return searchedResp;
    }

    public void setSearchedResp(List<SearchedResp> searchedResp) {
        this.searchedResp = searchedResp;
    }
    public class SearchedResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("epin")
        @Expose
        private String epin;
        @SerializedName("profile_img")
        @Expose
        private String profileImg;
        @SerializedName("full_name")
        @Expose
        private String fullName;
        @SerializedName("gender")
        @Expose
        private String gender;
        @SerializedName("name_visiblity")
        @Expose
        private String nameVisiblity;
        @SerializedName("contact_visiblity")
        @Expose
        private String contactVisiblity;
        @SerializedName("dob")
        @Expose
        private String dob;
        @SerializedName("mother_tounge_id")
        @Expose
        private String motherToungeId;
        @SerializedName("height_name")
        @Expose
        private String heightName;
        @SerializedName("country_name")
        @Expose
        private String countryName;
        @SerializedName("state_name")
        @Expose
        private String stateName;
        @SerializedName("city_name")
        @Expose
        private String cityName;
        @SerializedName("religion_id")
        @Expose
        private String religionId;
        @SerializedName("caste_id")
        @Expose
        private String casteId;
        @SerializedName("subcaste_id")
        @Expose
        private String subcasteId;
        @SerializedName("sect_id")
        @Expose
        private String sectId;
        @SerializedName("jammat_id")
        @Expose
        private String jammatId;
        @SerializedName("income_id")
        @Expose
        private String incomeId;
        @SerializedName("occupation_id")
        @Expose
        private String occupationId;
        @SerializedName("high_edu_id")
        @Expose
        private String highEduId;
        @SerializedName("martial_status_id")
        @Expose
        private String martialStatusId;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getEpin() {
            return epin;
        }

        public void setEpin(String epin) {
            this.epin = epin;
        }

        public String getProfileImg() {
            return profileImg;
        }

        public void setProfileImg(String profileImg) {
            this.profileImg = profileImg;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getNameVisiblity() {
            return nameVisiblity;
        }

        public void setNameVisiblity(String nameVisiblity) {
            this.nameVisiblity = nameVisiblity;
        }

        public String getContactVisiblity() {
            return contactVisiblity;
        }

        public void setContactVisiblity(String contactVisiblity) {
            this.contactVisiblity = contactVisiblity;
        }

        public String getDob() {
            return dob;
        }

        public void setDob(String dob) {
            this.dob = dob;
        }

        public String getMotherToungeId() {
            return motherToungeId;
        }

        public void setMotherToungeId(String motherToungeId) {
            this.motherToungeId = motherToungeId;
        }

        public String getHeightName() {
            return heightName;
        }

        public void setHeightName(String heightName) {
            this.heightName = heightName;
        }

        public String getCountryName() {
            return countryName;
        }

        public void setCountryName(String countryName) {
            this.countryName = countryName;
        }

        public String getStateName() {
            return stateName;
        }

        public void setStateName(String stateName) {
            this.stateName = stateName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getReligionId() {
            return religionId;
        }

        public void setReligionId(String religionId) {
            this.religionId = religionId;
        }

        public String getCasteId() {
            return casteId;
        }

        public void setCasteId(String casteId) {
            this.casteId = casteId;
        }

        public String getSubcasteId() {
            return subcasteId;
        }

        public void setSubcasteId(String subcasteId) {
            this.subcasteId = subcasteId;
        }

        public String getSectId() {
            return sectId;
        }

        public void setSectId(String sectId) {
            this.sectId = sectId;
        }

        public String getJammatId() {
            return jammatId;
        }

        public void setJammatId(String jammatId) {
            this.jammatId = jammatId;
        }

        public String getIncomeId() {
            return incomeId;
        }

        public void setIncomeId(String incomeId) {
            this.incomeId = incomeId;
        }

        public String getOccupationId() {
            return occupationId;
        }

        public void setOccupationId(String occupationId) {
            this.occupationId = occupationId;
        }

        public String getHighEduId() {
            return highEduId;
        }

        public void setHighEduId(String highEduId) {
            this.highEduId = highEduId;
        }

        public String getMartialStatusId() {
            return martialStatusId;
        }

        public void setMartialStatusId(String martialStatusId) {
            this.martialStatusId = martialStatusId;
        }
    }
}
