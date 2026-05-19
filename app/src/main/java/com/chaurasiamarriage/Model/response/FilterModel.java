package com.chaurasiamarriage.Model.response;

public class FilterModel {
    String id, name, sub_id, type;

    public FilterModel(String id ,String sub_id, String name, String type) {
        this.id = id;
        this.name = name;
        this.sub_id = sub_id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSub_id() {
        return sub_id;
    }

    public void setSub_id(String sub_id) {
        this.sub_id = sub_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
