package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsFavMusicModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("favmusicopt_resp")
    @Expose
    private List<FavmusicoptResp> favmusicoptResp = null;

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

    public List<FavmusicoptResp> getFavmusicoptResp() {
        return favmusicoptResp;
    }

    public void setFavmusicoptResp(List<FavmusicoptResp> favmusicoptResp) {
        this.favmusicoptResp = favmusicoptResp;
    }
    public class FavmusicoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("music_name")
        @Expose
        private String musicName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMusicName() {
            return musicName;
        }

        public void setMusicName(String musicName) {
            this.musicName = musicName;
        }

    }
}
