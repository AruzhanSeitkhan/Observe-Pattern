package com.channel;

public class Demo {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel("AruzhanVlogs");

        User a = new User("Dana");
        User b = new User("Aliya");
        User c = new User("Aru");

        channel.subscribe(a);
        channel.subscribe(b);
        channel.subscribe(c);

        channel.uploadVideo("My Trip to Almaty");
        channel.uploadVideo("Holidays");

        channel.unsubscribe(b);
        channel.uploadVideo("New Year Vlog 2025");
    }
}
