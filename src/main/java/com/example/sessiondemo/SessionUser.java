package com.example.sessiondemo;

public class SessionUser {
    private String username;
    private long loginTime;

    public SessionUser(String username) {
        this.username = username;
        this.loginTime = System.currentTimeMillis();
    }

    public String getUsername() {
        return username; 
    }

    public long getLoginTime() {
        return loginTime;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setLoginTime(long loginTime) {
        this.loginTime = loginTime;
    }

}
