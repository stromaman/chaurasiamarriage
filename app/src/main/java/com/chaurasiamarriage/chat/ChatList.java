package com.chaurasiamarriage.chat;

public class ChatList {
    private String mobile, name, message, data , time;

    public ChatList(String mobile, String name, String message, String data, String time) {
        this.mobile = mobile;
        this.name = name;
        this.message = message;
        this.data = data;
        this.time = time;
    }

    public String getMobile() {
        return mobile;
    }

    public String getName() {
        return name;
    }

    public String getMessage() {
        return message;
    }

    public String getData() {
        return data;
    }

    public String getTime() {
        return time;
    }
}
