package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ProfileAccessModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("access")
    @Expose
    private Access access;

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

    public Access getAccess() {
        return access;
    }

    public void setAccess(Access access) {
        this.access = access;
    }

    public class Access {

        @SerializedName("contact")
        @Expose
        private String contact;
        @SerializedName("voice_call")
        @Expose
        private String voiceCall;
        @SerializedName("video_call")
        @Expose
        private String videoCall;
        @SerializedName("profile_visibility")
        @Expose
        private String profileVisibility;
        @SerializedName("astrology")
        @Expose
        private String astrology;

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getVoiceCall() {
            return voiceCall;
        }

        public void setVoiceCall(String voiceCall) {
            this.voiceCall = voiceCall;
        }

        public String getVideoCall() {
            return videoCall;
        }

        public void setVideoCall(String videoCall) {
            this.videoCall = videoCall;
        }

        public String getProfileVisibility() {
            return profileVisibility;
        }

        public void setProfileVisibility(String profileVisibility) {
            this.profileVisibility = profileVisibility;
        }

        public String getAstrology() {
            return astrology;
        }

        public void setAstrology(String astrology) {
            this.astrology = astrology;
        }

    }
}
