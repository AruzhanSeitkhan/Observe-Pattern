package com.channel;

public class User implements Subscriber {
    private final String username;

    public User(String username) {
        this.username = username;
    }

    @Override
    public void update(String channelName, String videoTitle) {
        System.out.println(username + " received notification: "
                + channelName + " uploaded \"" + videoTitle + "\"");
    }
}
