package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RegistrationModel1 {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("registerf1_resp")
    @Expose
    private Registerf1Resp registerf1Resp;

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

    public Registerf1Resp getRegisterf1Resp() {
        return registerf1Resp;
    }

    public void setRegisterf1Resp(Registerf1Resp registerf1Resp) {
        this.registerf1Resp = registerf1Resp;
    }

    public class Registerf1Resp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("reg_id")
        @Expose
        private String regId;
        @SerializedName("device_id")
        @Expose
        private String deviceId;
        @SerializedName("firebase_id")
        @Expose
        private String firebaseId;
        @SerializedName("reg_for")
        @Expose
        private String regFor;
        @SerializedName("name")
        @Expose
        private String name;
        @SerializedName("gender")
        @Expose
        private String gender;
        @SerializedName("email")
        @Expose
        private String email;
        @SerializedName("phone")
        @Expose
        private String phone;
        @SerializedName("dob")
        @Expose
        private String dob;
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

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getRegId() {
            return regId;
        }

        public void setRegId(String regId) {
            this.regId = regId;
        }

        public String getDeviceId() {
            return deviceId;
        }

        public void setDeviceId(String deviceId) {
            this.deviceId = deviceId;
        }

        public String getFirebaseId() {
            return firebaseId;
        }

        public void setFirebaseId(String firebaseId) {
            this.firebaseId = firebaseId;
        }

        public String getRegFor() {
            return regFor;
        }

        public void setRegFor(String regFor) {
            this.regFor = regFor;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getDob() {
            return dob;
        }

        public void setDob(String dob) {
            this.dob = dob;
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

    }
}
