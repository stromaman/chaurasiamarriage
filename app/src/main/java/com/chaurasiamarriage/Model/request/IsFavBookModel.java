package com.chaurasiamarriage.Model.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class IsFavBookModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("favbookopt_resp")
    @Expose
    private List<FavbookoptResp> favbookoptResp = null;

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

    public List<FavbookoptResp> getFavbookoptResp() {
        return favbookoptResp;
    }

    public void setFavbookoptResp(List<FavbookoptResp> favbookoptResp) {
        this.favbookoptResp = favbookoptResp;
    }

    public class FavbookoptResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("book_name")
        @Expose
        private String bookName;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getBookName() {
            return bookName;
        }

        public void setBookName(String bookName) {
            this.bookName = bookName;
        }

    }
}
