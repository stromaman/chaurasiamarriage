package com.chaurasiamarriage.Utils;

import android.content.Context;
import android.content.SharedPreferences;

public class MyPreferences {
    private static MyPreferences mInstance;
    private static Context mCtx;

    private static final String SHARED_PREFF_NAME = "mysharedpref12";
    public static final String reg_id = "reg";
    public static final String reg_status = "regstatus";
    public static final String update_id1 = "update1";
    public static final String update_id2 = "update2";
    public static final String update_id3 = "update3";
    public static final String update_id4 = "familyupdate";
    public static final String token = "token";
    public static final String profile_pic = "profile";

    public static final String full_name = "name";
    public static final String email = "mail";
    public static final String reg_for = "reg";
    public static final String name_visiblity = "nvisiblity";
    public static final String gender = "gender";
    public static final String mobile = "mobile";
    public static final String contact_visiblity = "cvisiblity";
    public static final String height = "hight";
    public static final String country = "country";
    public static final String state = "state";
    public static final String city = "city";
    public static final String about = "about";
    public static final String userId = "userid";
    public static final String epin = "epin";
    public static final String membership = "member";

    public static final String access_token = "access_token";


    public MyPreferences(Context context) {
        mCtx = context;
    }

    public static synchronized MyPreferences getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new MyPreferences(context);
        }
        return mInstance;
    }

    public boolean logout() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.clear();
        editor.commit();
        return true;
    }


    public boolean saveReg(String id, String status){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(reg_id,id);
        editor.putString(reg_status,status);
        editor.apply();
        return true;
    }

    public boolean saveUpdateId1(String id){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(update_id1,id);
        editor.apply();
        return true;
    }
    public boolean saveUpdateId2(String id){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(update_id2,id);
        editor.apply();
        return true;
    }
    public boolean saveUpdateId3(String id){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(update_id3,id);
        editor.apply();
        return true;
    }

    public boolean saveUpdateId4(String id){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(update_id4,id);
        editor.apply();
        return true;
    }

    public boolean saveToken(String id){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(token,id);
        editor.apply();
        return true;
    }

    public boolean saveMembershipStatus(String member){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(membership,member);
        editor.apply();
        return true;
    }

    public boolean saveMobile(String mob){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(mobile,mob);
        editor.apply();
        return true;
    }

    public boolean saveImage(String img){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(profile_pic,img);
        editor.apply();
        return true;
    }

    public boolean saveLogin(String name, String mail, String regFor, String NameVisiblity, String Gender, String Mobile, String ContactVisiblity, String Height, String Country, String State, String City, String About, String userid, String Epin){
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(full_name,name);
        editor.putString(email,mail);
        editor.putString(reg_for,regFor);
        editor.putString(name_visiblity,NameVisiblity);
        editor.putString(gender,Gender);
        editor.putString(mobile,Mobile);
        editor.putString(contact_visiblity,ContactVisiblity);
        editor.putString(height,Height);
        editor.putString(country,Country);
        editor.putString(state,State);
        editor.putString(city,City);
        editor.putString(about,About);
        editor.putString(userId,userid);
        editor.putString(epin,Epin);
        editor.apply();
        return true;
    }


    public String getReg_id() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(reg_id, null);
    }
    public String getReg_status() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(reg_status, null);
    }
    public String getUpdate_id1() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(update_id1, null);
    }
    public String getUpdate_id2() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(update_id2, null);
    }
    public String getUpdate_id3() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(update_id3, null);
    }
    public String getUpdate_id4() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(update_id4, null);
    }
    public String getToken() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(token, null);
    }
    public String getProfile_pic() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(profile_pic, null);
    }

    public String getFull_name() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(full_name, null);
    }
    public String getEmail() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(email, null);
    }
    public String getReg_for() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(reg_for, null);
    }
    public String getName_visiblity() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(name_visiblity, null);
    }
    public String getGender() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(gender, null);
    }
    public String getMobile() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(mobile, null);
    }
    public String getContact_visiblity() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(contact_visiblity, null);
    }
    public String getHeight() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(height, null);
    }
    public String getCountry() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(country, null);
    }
    public String getState() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(state, null);
    }
    public String getCity() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(city, null);
    }
    public String getAbout() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(about, null);
    }

    public String getAccess_token() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(token, null);
    }
    public String getUserId() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(userId, null);
    }
    public String getEpin() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(epin, null);
    }
    public String getMembership() {
        SharedPreferences settings = mCtx.getSharedPreferences(SHARED_PREFF_NAME, Context.MODE_PRIVATE);
        return settings.getString(membership, null);
    }
}

