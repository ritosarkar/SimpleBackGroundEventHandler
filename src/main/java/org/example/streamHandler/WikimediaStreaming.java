package org.example.streamHandler;

import com.launchdarkly.eventsource.ConnectStrategy;
import com.launchdarkly.eventsource.EventSource;
import com.launchdarkly.eventsource.background.BackgroundEventSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.util.concurrent.TimeUnit;

public class WikimediaStreaming {

    private static final Logger log = LoggerFactory.getLogger(WikimediaStreaming.class);
    private final WikimediaHandler wikimediaHandler;

    public WikimediaStreaming(WikimediaHandler wikimediaHandler) {
        this.wikimediaHandler = wikimediaHandler;
    }

    public WikimediaHandler getWikimediaHandler() {
        return wikimediaHandler;
    }

    public void evetStreaming() throws InterruptedException {
        log.info("Streaming event");

        String streamUrl = "https://stream.wikimedia.org/v2/stream/recentchange";
        BackgroundEventSource.Builder backGroundEventSource =
                new BackgroundEventSource.Builder(wikimediaHandler,
                        new EventSource.Builder( ConnectStrategy.http(URI.create(streamUrl))
                                .header("user-agent","kafka-stream")
                                .connectTimeout(10, TimeUnit.MINUTES)
                        )
                ).threadPriority(Thread.MAX_PRIORITY);

        BackgroundEventSource eventSource = backGroundEventSource.build();
        eventSource.start();

        TimeUnit.SECONDS.sleep(10);
    }
}

