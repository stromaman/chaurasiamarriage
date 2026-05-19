package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LoginModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("login_response")
    @Expose
    private LoginResponse loginResponse;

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

    public LoginResponse getLoginResponse() {
        return loginResponse;
    }

    public void setLoginResponse(LoginResponse loginResponse) {
        this.loginResponse = loginResponse;
    }

    public class LoginResponse {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("token")
        @Expose
        private String token;
        @SerializedName("full_name")
        @Expose
        private String fullName;
        @SerializedName("email")
        @Expose
        private String email;
        @SerializedName("reg_for")
        @Expose
        private String regFor;
        @SerializedName("name_visiblity")
        @Expose
        private String nameVisiblity;
        @SerializedName("gender")
        @Expose
        private String gender;
        @SerializedName("mobile")
        @Expose
        private String mobile;
        @SerializedName("dob")
        @Expose
        private String dob;
        @SerializedName("contact_visiblity")
        @Expose
        private String contactVisiblity;
        @SerializedName("height")
        @Expose
        private String height;
        @SerializedName("country")
        @Expose
        private String country;
        @SerializedName("country_name")
        @Expose
        private String countryName;
        @SerializedName("state")
        @Expose
        private String state;
        @SerializedName("state_name")
        @Expose
        private String stateName;
        @SerializedName("city")
        @Expose
        private String city;
        @SerializedName("city_name")
        @Expose
        private String cityName;
        @SerializedName("status")
        @Expose
        private String status;
        @SerializedName("added_on")
        @Expose
        private String addedOn;
        @SerializedName("education")
        @Expose
        private String education;
        @SerializedName("social")
        @Expose
        private String social;
        @SerializedName("family")
        @Expose
        private String family;
        @SerializedName("reg_status")
        @Expose
        private String regStatus;
        @SerializedName("about")
        @Expose
        private String about;
        @SerializedName("membership")
        @Expose
        private String membership;
        @SerializedName("verified")
        @Expose
        private String verified;
        @SerializedName("epin")
        @Expose
        private String epin;
        @SerializedName("profile_img")
        @Expose
        private String profileImg;


        public String getMembership() {
            return membership;
        }

        public void setMembership(String membership) {
            this.membership = membership;
        }

        public String getVerified() {
            return verified;
        }

        public void setVerified(String verified) {
            this.verified = verified;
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

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getRegFor() {
            return regFor;
        }

        public void setRegFor(String regFor) {
            this.regFor = regFor;
        }

        public String getNameVisiblity() {
            return nameVisiblity;
        }

        public void setNameVisiblity(String nameVisiblity) {
            this.nameVisiblity = nameVisiblity;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getDob() {
            return dob;
        }

        public void setDob(String dob) {
            this.dob = dob;
        }

        public String getContactVisiblity() {
            return contactVisiblity;
        }

        public void setContactVisiblity(String contactVisiblity) {
            this.contactVisiblity = contactVisiblity;
        }

        public String getHeight() {
            return height;
        }

        public void setHeight(String height) {
            this.height = height;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getCountryName() {
            return countryName;
        }

        public void setCountryName(String countryName) {
            this.countryName = countryName;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateName() {
            return stateName;
        }

        public void setStateName(String stateName) {
            this.stateName = stateName;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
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

        public String getEducation() {
            return education;
        }

        public void setEducation(String education) {
            this.education = education;
        }

        public String getSocial() {
            return social;
        }

        public void setSocial(String social) {
            this.social = social;
        }

        public String getFamily() {
            return family;
        }

        public void setFamily(String family) {
            this.family = family;
        }

        public String getRegStatus() {
            return regStatus;
        }

        public void setRegStatus(String regStatus) {
            this.regStatus = regStatus;
        }

        public String getAbout() {
            return about;
        }

        public void setAbout(String about) {
            this.about = about;
        }

    }
}
