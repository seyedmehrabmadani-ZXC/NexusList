package com.example.nexuslist;

public class UserModel {
    private String fullName;
    private String jobTitle;
    private int avatarRes;

    public UserModel(String fullName, String jobTitle, int avatarRes) {
        this.fullName = fullName;
        this.jobTitle = jobTitle;
        this.avatarRes = avatarRes;
    }

    public String getFullName() {
        return fullName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public int getAvatarRes() {
        return avatarRes;
    }
}