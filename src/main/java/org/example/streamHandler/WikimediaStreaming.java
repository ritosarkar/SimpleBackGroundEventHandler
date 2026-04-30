package org.example.streamHandler;

import com.launchdarkly.eventsource.EventSource;
import com.launchdarkly.eventsource.background.BackgroundEventSource;

import java.net.URI;
import java.util.concurrent.TimeUnit;

public class WikimediaStreaming {

    private final WikimediaHandler wikimediaHandler;

    public WikimediaStreaming(WikimediaHandler wikimediaHandler) {
        this.wikimediaHandler = wikimediaHandler;
    }

    public WikimediaHandler getWikimediaHandler() {
        return wikimediaHandler;
    }

    public void evetStreaming() throws InterruptedException {
        String streamUrl = "https://stream.wikimedia.org/v2/stream/recentchange";
        BackgroundEventSource.Builder backGroundEventSource =
                new BackgroundEventSource.Builder(wikimediaHandler,
                        new EventSource.Builder(URI.create(streamUrl)));
        try (BackgroundEventSource eventSource = backGroundEventSource.build()) {
            eventSource.start();
        }
        TimeUnit.SECONDS.sleep(10);
    }
}

