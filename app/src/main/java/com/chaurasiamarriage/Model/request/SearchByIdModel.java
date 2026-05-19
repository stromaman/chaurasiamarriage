package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class SearchByIdModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("search_profile")
    @Expose
    private SearchProfile searchProfile;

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

    public SearchProfile getSearchProfile() {
        return searchProfile;
    }

    public void setSearchProfile(SearchProfile searchProfile) {
        this.searchProfile = searchProfile;
    }
    public class SearchProfile {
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
        @SerializedName("email")
        @Expose
        private String email;
        @SerializedName("mobile")
        @Expose
        private String mobile;
        @SerializedName("name_visiblity")
        @Expose
        private String nameVisiblity;
        @SerializedName("contact_visiblity")
        @Expose
        private String contactVisiblity;
        @SerializedName("dob")
        @Expose
        private String dob;
        @SerializedName("height_id")
        @Expose
        private String heightId;
        @SerializedName("height_name")
        @Expose
        private String heightName;
        @SerializedName("country_id")
        @Expose
        private String countryId;
        @SerializedName("country_name")
        @Expose
        private String countryName;
        @SerializedName("state_id")
        @Expose
        private String stateId;
        @SerializedName("state_name")
        @Expose
        private String stateName;
        @SerializedName("city_id")
        @Expose
        private String cityId;
        @SerializedName("city_name")
        @Expose
        private String cityName;
        @SerializedName("about")
        @Expose
        private String about;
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
        @SerializedName("martial_status_id")
        @Expose
        private String martialStatusId;
        @SerializedName("have_children_id")
        @Expose
        private String haveChildrenId;
        @SerializedName("mother_tounge_id")
        @Expose
        private String motherToungeId;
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
        @SerializedName("casteno_bar")
        @Expose
        private String castenoBar;
        @SerializedName("horoscope_id")
        @Expose
        private String horoscopeId;
        @SerializedName("manglik_id")
        @Expose
        private String manglikId;
        @SerializedName("family_status")
        @Expose
        private String familyStatus;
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
        @SerializedName("total_brother")
        @Expose
        private String totalBrother;
        @SerializedName("brother_married")
        @Expose
        private String brotherMarried;
        @SerializedName("total_sister")
        @Expose
        private String totalSister;
        @SerializedName("sister_married")
        @Expose
        private String sisterMarried;
        @SerializedName("fd_country")
        @Expose
        private String fdCountry;
        @SerializedName("fd_state")
        @Expose
        private String fdState;
        @SerializedName("fd_city")
        @Expose
        private String fdCity;
        @SerializedName("gotra")
        @Expose
        private String gotra;
        @SerializedName("vcall_all")
        @Expose
        private String vcallAll;
        @SerializedName("vcall_one")
        @Expose
        private String vcallOne;
        @SerializedName("vtimefrom")
        @Expose
        private String vtimefrom;
        @SerializedName("vtimeto")
        @Expose
        private String vtimeto;
        @SerializedName("vidcall_all")
        @Expose
        private String vidcallAll;
        @SerializedName("vidcall_one")
        @Expose
        private String vidcallOne;
        @SerializedName("vidtime_from")
        @Expose
        private String vidtimeFrom;
        @SerializedName("vidtime_to")
        @Expose
        private String vidtimeTo;
        @SerializedName("reg_status")
        @Expose
        private String regStatus;
        @SerializedName("token")
        @Expose
        private String token;
        @SerializedName("membership")
        @Expose
        private String membership;
        @SerializedName("verified")
        @Expose
        private String verified;
        @SerializedName("reg_for")
        @Expose
        private String regFor;

        public String getRegFor() {
            return regFor;
        }

        public void setRegFor(String regFor) {
            this.regFor = regFor;
        }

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

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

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

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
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

        public String getHeightId() {
            return heightId;
        }

        public void setHeightId(String heightId) {
            this.heightId = heightId;
        }

        public String getHeightName() {
            return heightName;
        }

        public void setHeightName(String heightName) {
            this.heightName = heightName;
        }

        public String getCountryId() {
            return countryId;
        }

        public void setCountryId(String countryId) {
            this.countryId = countryId;
        }

        public String getCountryName() {
            return countryName;
        }

        public void setCountryName(String countryName) {
            this.countryName = countryName;
        }

        public String getStateId() {
            return stateId;
        }

        public void setStateId(String stateId) {
            this.stateId = stateId;
        }

        public String getStateName() {
            return stateName;
        }

        public void setStateName(String stateName) {
            this.stateName = stateName;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getAbout() {
            return about;
        }

        public void setAbout(String about) {
            this.about = about;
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

        public String getMartialStatusId() {
            return martialStatusId;
        }

        public void setMartialStatusId(String martialStatusId) {
            this.martialStatusId = martialStatusId;
        }

        public String getHaveChildrenId() {
            return haveChildrenId;
        }

        public void setHaveChildrenId(String haveChildrenId) {
            this.haveChildrenId = haveChildrenId;
        }

        public String getMotherToungeId() {
            return motherToungeId;
        }

        public void setMotherToungeId(String motherToungeId) {
            this.motherToungeId = motherToungeId;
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

        public String getCastenoBar() {
            return castenoBar;
        }

        public void setCastenoBar(String castenoBar) {
            this.castenoBar = castenoBar;
        }

        public String getHoroscopeId() {
            return horoscopeId;
        }

        public void setHoroscopeId(String horoscopeId) {
            this.horoscopeId = horoscopeId;
        }

        public String getManglikId() {
            return manglikId;
        }

        public void setManglikId(String manglikId) {
            this.manglikId = manglikId;
        }

        public String getFamilyStatus() {
            return familyStatus;
        }

        public void setFamilyStatus(String familyStatus) {
            this.familyStatus = familyStatus;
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

        public String getTotalBrother() {
            return totalBrother;
        }

        public void setTotalBrother(String totalBrother) {
            this.totalBrother = totalBrother;
        }

        public String getBrotherMarried() {
            return brotherMarried;
        }

        public void setBrotherMarried(String brotherMarried) {
            this.brotherMarried = brotherMarried;
        }

        public String getTotalSister() {
            return totalSister;
        }

        public void setTotalSister(String totalSister) {
            this.totalSister = totalSister;
        }

        public String getSisterMarried() {
            return sisterMarried;
        }

        public void setSisterMarried(String sisterMarried) {
            this.sisterMarried = sisterMarried;
        }

        public String getFdCountry() {
            return fdCountry;
        }

        public void setFdCountry(String fdCountry) {
            this.fdCountry = fdCountry;
        }

        public String getFdState() {
            return fdState;
        }

        public void setFdState(String fdState) {
            this.fdState = fdState;
        }

        public String getFdCity() {
            return fdCity;
        }

        public void setFdCity(String fdCity) {
            this.fdCity = fdCity;
        }

        public String getGotra() {
            return gotra;
        }

        public void setGotra(String gotra) {
            this.gotra = gotra;
        }

        public String getVcallAll() {
            return vcallAll;
        }

        public void setVcallAll(String vcallAll) {
            this.vcallAll = vcallAll;
        }

        public String getVcallOne() {
            return vcallOne;
        }

        public void setVcallOne(String vcallOne) {
            this.vcallOne = vcallOne;
        }

        public String getVtimefrom() {
            return vtimefrom;
        }

        public void setVtimefrom(String vtimefrom) {
            this.vtimefrom = vtimefrom;
        }

        public String getVtimeto() {
            return vtimeto;
        }

        public void setVtimeto(String vtimeto) {
            this.vtimeto = vtimeto;
        }

        public String getVidcallAll() {
            return vidcallAll;
        }

        public void setVidcallAll(String vidcallAll) {
            this.vidcallAll = vidcallAll;
        }

        public String getVidcallOne() {
            return vidcallOne;
        }

        public void setVidcallOne(String vidcallOne) {
            this.vidcallOne = vidcallOne;
        }

        public String getVidtimeFrom() {
            return vidtimeFrom;
        }

        public void setVidtimeFrom(String vidtimeFrom) {
            this.vidtimeFrom = vidtimeFrom;
        }

        public String getVidtimeTo() {
            return vidtimeTo;
        }

        public void setVidtimeTo(String vidtimeTo) {
            this.vidtimeTo = vidtimeTo;
        }

        public String getRegStatus() {
            return regStatus;
        }

        public void setRegStatus(String regStatus) {
            this.regStatus = regStatus;
        }


    }
}
