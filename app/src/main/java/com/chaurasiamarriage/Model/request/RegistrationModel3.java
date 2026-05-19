package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RegistrationModel3 {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("registerf3_resp")
    @Expose
    private Registerf3Resp registerf3Resp;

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

    public Registerf3Resp getRegisterf3Resp() {
        return registerf3Resp;
    }

    public void setRegisterf3Resp(Registerf3Resp registerf3Resp) {
        this.registerf3Resp = registerf3Resp;
    }

    public class Registerf3Resp {

        @SerializedName("id")
        @Expose
        private String id;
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
