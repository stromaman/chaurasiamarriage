package com.chaurasiamarriage.Model.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LifeStyleResponse {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("lifestyle_resp")
    @Expose
    private LifestyleResp lifestyleResp;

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

    public LifestyleResp getLifestyleResp() {
        return lifestyleResp;
    }

    public void setLifestyleResp(LifestyleResp lifestyleResp) {
        this.lifestyleResp = lifestyleResp;
    }

    public class LifestyleResp {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("cust_id")
        @Expose
        private String custId;
        @SerializedName("dietary_habits")
        @Expose
        private String dietaryHabits;
        @SerializedName("drinking_habits")
        @Expose
        private String drinkingHabits;
        @SerializedName("smoking_habits")
        @Expose
        private String smokingHabits;
        @SerializedName("opentopets")
        @Expose
        private String opentopets;
        @SerializedName("ownahouse")
        @Expose
        private String ownahouse;
        @SerializedName("owanacar")
        @Expose
        private String owanacar;
        @SerializedName("lang_speak")
        @Expose
        private String langSpeak;
        @SerializedName("foodicook")
        @Expose
        private String foodicook;
        @SerializedName("hobbies")
        @Expose
        private String hobbies;
        @SerializedName("interests")
        @Expose
        private String interests;
        @SerializedName("favmusic")
        @Expose
        private String favmusic;
        @SerializedName("favbooks")
        @Expose
        private String favbooks;
        @SerializedName("dress_style")
        @Expose
        private String dressStyle;
        @SerializedName("sports")
        @Expose
        private String sports;
        @SerializedName("cuisine")
        @Expose
        private String cuisine;
        @SerializedName("movies")
        @Expose
        private String movies;
        @SerializedName("fav_read")
        @Expose
        private String favRead;
        @SerializedName("tv_shows")
        @Expose
        private String tvShows;
        @SerializedName("vacation_destination")
        @Expose
        private String vacationDestination;
        @SerializedName("status")
        @Expose
        private String status;
        @SerializedName("blood_group")
        @Expose
        private String bloodGroup;

        public String getBloodGroup() {
            return bloodGroup;
        }

        public void setBloodGroup(String bloodGroup) {
            this.bloodGroup = bloodGroup;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getCustId() {
            return custId;
        }

        public void setCustId(String custId) {
            this.custId = custId;
        }

        public String getDietaryHabits() {
            return dietaryHabits;
        }

        public void setDietaryHabits(String dietaryHabits) {
            this.dietaryHabits = dietaryHabits;
        }

        public String getDrinkingHabits() {
            return drinkingHabits;
        }

        public void setDrinkingHabits(String drinkingHabits) {
            this.drinkingHabits = drinkingHabits;
        }

        public String getSmokingHabits() {
            return smokingHabits;
        }

        public void setSmokingHabits(String smokingHabits) {
            this.smokingHabits = smokingHabits;
        }

        public String getOpentopets() {
            return opentopets;
        }

        public void setOpentopets(String opentopets) {
            this.opentopets = opentopets;
        }

        public String getOwnahouse() {
            return ownahouse;
        }

        public void setOwnahouse(String ownahouse) {
            this.ownahouse = ownahouse;
        }

        public String getOwanacar() {
            return owanacar;
        }

        public void setOwanacar(String owanacar) {
            this.owanacar = owanacar;
        }

        public String getLangSpeak() {
            return langSpeak;
        }

        public void setLangSpeak(String langSpeak) {
            this.langSpeak = langSpeak;
        }

        public String getFoodicook() {
            return foodicook;
        }

        public void setFoodicook(String foodicook) {
            this.foodicook = foodicook;
        }

        public String getHobbies() {
            return hobbies;
        }

        public void setHobbies(String hobbies) {
            this.hobbies = hobbies;
        }

        public String getInterests() {
            return interests;
        }

        public void setInterests(String interests) {
            this.interests = interests;
        }

        public String getFavmusic() {
            return favmusic;
        }

        public void setFavmusic(String favmusic) {
            this.favmusic = favmusic;
        }

        public String getFavbooks() {
            return favbooks;
        }

        public void setFavbooks(String favbooks) {
            this.favbooks = favbooks;
        }

        public String getDressStyle() {
            return dressStyle;
        }

        public void setDressStyle(String dressStyle) {
            this.dressStyle = dressStyle;
        }

        public String getSports() {
            return sports;
        }

        public void setSports(String sports) {
            this.sports = sports;
        }

        public String getCuisine() {
            return cuisine;
        }

        public void setCuisine(String cuisine) {
            this.cuisine = cuisine;
        }

        public String getMovies() {
            return movies;
        }

        public void setMovies(String movies) {
            this.movies = movies;
        }

        public String getFavRead() {
            return favRead;
        }

        public void setFavRead(String favRead) {
            this.favRead = favRead;
        }

        public String getTvShows() {
            return tvShows;
        }

        public void setTvShows(String tvShows) {
            this.tvShows = tvShows;
        }

        public String getVacationDestination() {
            return vacationDestination;
        }

        public void setVacationDestination(String vacationDestination) {
            this.vacationDestination = vacationDestination;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

    }
}
