package com.channel;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Channel {
    private final String name;
    private final List<Subscriber> subscribers = new ArrayList<>();

    public YouTubeChannel(String name) {
        this.name = name;
    }

    @Override
    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for (Subscriber s : subscribers) {
            s.update(name, videoTitle);
        }
    }

    public void uploadVideo(String title) {
        System.out.println(name + " uploaded a new video: " + title);
        notifySubscribers(title);
    }
}