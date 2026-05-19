package com.chaurasiamarriage.Model.request;

import com.chaurasiamarriage.Model.response.Caste;
import com.chaurasiamarriage.Model.response.Horoscopeoption;
import com.chaurasiamarriage.Model.response.Jammat;
import com.chaurasiamarriage.Model.response.Manglikoption;
import com.chaurasiamarriage.Model.response.Sect;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;


import java.util.List;

public class ReligionDetailModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("religiondetail_resp")
    @Expose
    private ReligiondetailResp religiondetailResp;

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

    public ReligiondetailResp getReligiondetailResp() {
        return religiondetailResp;
    }

    public void setReligiondetailResp(ReligiondetailResp religiondetailResp) {
        this.religiondetailResp = religiondetailResp;
    }

    public class ReligiondetailResp {

        @SerializedName("seclist")
        @Expose
        private List<Sect> seclist = null;
        @SerializedName("jammatlist")
        @Expose
        private List<Jammat> jammatlist = null;
        @SerializedName("castelist")
        @Expose
        private List<Caste> castelist = null;
        @SerializedName("horoscopeoption")
        @Expose
        private List<Horoscopeoption> horoscopeoption = null;
        @SerializedName("manglikoption")
        @Expose
        private List<Manglikoption> manglikoption = null;

        public List<Sect> getSeclist() {
            return seclist;
        }

        public void setSeclist(List<Sect> seclist) {
            this.seclist = seclist;
        }

        public List<Jammat> getJammatlist() {
            return jammatlist;
        }

        public void setJammatlist(List<Jammat> jammatlist) {
            this.jammatlist = jammatlist;
        }

        public List<Caste> getCastelist() {
            return castelist;
        }

        public void setCastelist(List<Caste> castelist) {
            this.castelist = castelist;
        }

        public List<Horoscopeoption> getHoroscopeoption() {
            return horoscopeoption;
        }

        public void setHoroscopeoption(List<Horoscopeoption> horoscopeoption) {
            this.horoscopeoption = horoscopeoption;
        }

        public List<Manglikoption> getManglikoption() {
            return manglikoption;
        }

        public void setManglikoption(List<Manglikoption> manglikoption) {
            this.manglikoption = manglikoption;
        }

    }
}
