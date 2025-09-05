package com.example.myapplication;

public class LoginResponse {
    private String EM;  // Message từ API
    private User user;  // Thông tin người dùng

    // Getter và Setter cho EM
    public String getEM() {
        return EM;
    }

    public void setEM(String EM) {
        this.EM = EM;
    }

    // Getter và Setter cho User
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
