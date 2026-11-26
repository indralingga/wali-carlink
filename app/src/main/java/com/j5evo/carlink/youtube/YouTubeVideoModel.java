package com.j5evo.carlink.youtube;

public class YouTubeVideoModel {
    private final String id;
    private final String title;
    private final String channelTitle;
    private final String duration;
    private final String streamUrl;
    private final String category;

    public YouTubeVideoModel(String id, String title, String channelTitle, String duration, String streamUrl, String category) {
        this.id = id;
        this.title = title;
        this.channelTitle = channelTitle;
        this.duration = duration;
        this.streamUrl = streamUrl;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getChannelTitle() {
        return channelTitle;
    }

    public String getDuration() {
        return duration;
    }

    public String getStreamUrl() {
        return streamUrl;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return title + " (" + channelTitle + ")";
    }
}
