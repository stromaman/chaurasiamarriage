package com.chaurasiamarriage.Message;

public class MessagesList {
    private String name, mobile, lastMessages, profilePic;
    private int unseenMessages;

    public MessagesList(String name, String mobile, String lastMessages, int unseenMessages, String profilePic) {
        this.name = name;
        this.mobile = mobile;
        this.lastMessages = lastMessages;
        this.unseenMessages = unseenMessages;
        this.profilePic = profilePic;
    }

    public String getName() {
        return name;
    }

    public String getMobile() {
        return mobile;
    }

    public String getLastMessages() {
        return lastMessages;
    }

    public int getUnseenMessages() {
        return unseenMessages;
    }

    public String getProfilePic() {
        return profilePic;
    }
}
