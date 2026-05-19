package com.chaurasiamarriage.Firebase;

public class OnlineUsersList2 {
    String id, gender, pic, mobile, name, epin, name_visiblity;

    public OnlineUsersList2(String id, String gender, String pic, String mobile, String name, String epin, String name_visiblity) {
        this.id = id;
        this.gender = gender;
        this.pic = pic;
        this.mobile = mobile;
        this.name = name;
        this.epin = epin;
        this.name_visiblity = name_visiblity;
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEpin() {
        return epin;
    }

    public void setEpin(String epin) {
        this.epin = epin;
    }

    public String getName_visiblity() {
        return name_visiblity;
    }

    public void setName_visiblity(String name_visiblity) {
        this.name_visiblity = name_visiblity;
    }
}
