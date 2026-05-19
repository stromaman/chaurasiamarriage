package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class PartnerPrefResponse {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("preference")
    @Expose
    private Preference preference;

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

    public Preference getPreference() {
        return preference;
    }

    public void setPreference(Preference preference) {
        this.preference = preference;
    }

    public class Preference {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("min_age")
        @Expose
        private String minAge;
        @SerializedName("max_age")
        @Expose
        private String maxAge;
        @SerializedName("religion")
        @Expose
        private String religion;
        @SerializedName("seclist")
        @Expose
        private String seclist;
        @SerializedName("jammatlist")
        @Expose
        private String jammatlist;
        @SerializedName("castelist")
        @Expose
        private String castelist;
        @SerializedName("min_height")
        @Expose
        private String minHeight;
        @SerializedName("max_height")
        @Expose
        private String maxHeight;
        @SerializedName("mother_tongue")
        @Expose
        private String motherTongue;
        @SerializedName("min_income")
        @Expose
        private String minIncome;
        @SerializedName("max_income")
        @Expose
        private String maxIncome;
        @SerializedName("country")
        @Expose
        private String country;
        @SerializedName("state")
        @Expose
        private String state;
        @SerializedName("city")
        @Expose
        private String city;
        @SerializedName("all_profileorwithphoto")
        @Expose
        private String allProfileorwithphoto;
        @SerializedName("manglik_status")
        @Expose
        private String manglikStatus;
        @SerializedName("diet")
        @Expose
        private String diet;
        @SerializedName("education")
        @Expose
        private String education;
        @SerializedName("occupation")
        @Expose
        private String occupation;
        @SerializedName("user_id")
        @Expose
        private String userId;
        @SerializedName("status")
        @Expose
        private String status;
        @SerializedName("date")
        @Expose
        private String date;
        @SerializedName("about_partner")
        @Expose
        private String about_partner;

        public String getAbout_partner() {
            return about_partner;
        }

        public void setAbout_partner(String about_partner) {
            this.about_partner = about_partner;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMinAge() {
            return minAge;
        }

        public void setMinAge(String minAge) {
            this.minAge = minAge;
        }

        public String getMaxAge() {
            return maxAge;
        }

        public void setMaxAge(String maxAge) {
            this.maxAge = maxAge;
        }

        public String getReligion() {
            return religion;
        }

        public void setReligion(String religion) {
            this.religion = religion;
        }

        public String getSeclist() {
            return seclist;
        }

        public void setSeclist(String seclist) {
            this.seclist = seclist;
        }

        public String getJammatlist() {
            return jammatlist;
        }

        public void setJammatlist(String jammatlist) {
            this.jammatlist = jammatlist;
        }

        public String getCastelist() {
            return castelist;
        }

        public void setCastelist(String castelist) {
            this.castelist = castelist;
        }

        public String getMinHeight() {
            return minHeight;
        }

        public void setMinHeight(String minHeight) {
            this.minHeight = minHeight;
        }

        public String getMaxHeight() {
            return maxHeight;
        }

        public void setMaxHeight(String maxHeight) {
            this.maxHeight = maxHeight;
        }

        public String getMotherTongue() {
            return motherTongue;
        }

        public void setMotherTongue(String motherTongue) {
            this.motherTongue = motherTongue;
        }

        public String getMinIncome() {
            return minIncome;
        }

        public void setMinIncome(String minIncome) {
            this.minIncome = minIncome;
        }

        public String getMaxIncome() {
            return maxIncome;
        }

        public void setMaxIncome(String maxIncome) {
            this.maxIncome = maxIncome;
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

        public String getAllProfileorwithphoto() {
            return allProfileorwithphoto;
        }

        public void setAllProfileorwithphoto(String allProfileorwithphoto) {
            this.allProfileorwithphoto = allProfileorwithphoto;
        }

        public String getManglikStatus() {
            return manglikStatus;
        }

        public void setManglikStatus(String manglikStatus) {
            this.manglikStatus = manglikStatus;
        }

        public String getDiet() {
            return diet;
        }

        public void setDiet(String diet) {
            this.diet = diet;
        }

        public String getEducation() {
            return education;
        }

        public void setEducation(String education) {
            this.education = education;
        }

        public String getOccupation() {
            return occupation;
        }

        public void setOccupation(String occupation) {
            this.occupation = occupation;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

    }
}
