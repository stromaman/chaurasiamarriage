package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class AllowCallModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("video_call")
    @Expose
    private String videoCall;
    @SerializedName("voice_call")
    @Expose
    private String voiceCall;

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

    public String getVideoCall() {
        return videoCall;
    }

    public void setVideoCall(String videoCall) {
        this.videoCall = videoCall;
    }

    public String getVoiceCall() {
        return voiceCall;
    }

    public void setVoiceCall(String voiceCall) {
        this.voiceCall = voiceCall;
    }
}
