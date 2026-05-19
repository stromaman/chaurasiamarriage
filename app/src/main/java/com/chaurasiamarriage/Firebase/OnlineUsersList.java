package com.chaurasiamarriage.Firebase;

public class OnlineUsersList {
    String id, gender, pic, mobile;

    public OnlineUsersList(String id, String gender, String pic, String mobile) {
        this.id = id;
        this.gender = gender;
        this.pic = pic;
        this.mobile = mobile;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }
}
