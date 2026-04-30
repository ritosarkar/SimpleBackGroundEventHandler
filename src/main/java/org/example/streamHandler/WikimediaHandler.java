package org.example.streamHandler;

import com.launchdarkly.eventsource.MessageEvent;
import com.launchdarkly.eventsource.background.BackgroundEventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class WikimediaHandler implements BackgroundEventHandler {
    private static final Logger log = LoggerFactory.getLogger(WikimediaHandler.class);

    @Override
    public void onOpen() {
        log.info("Handler opened for streaming!!");
    }

    @Override
    public void onClosed() {
        log.info("Streaming has been closed!!");
    }

    @Override
    public void onComment(String comment) {
        log.info("Handler Comment {}", comment);
    }

    @Override
    public void onMessage(String event, MessageEvent messageEvent) {
        log.info("For streaming event {} , received message is\n{}", event, messageEvent.getData());
    }

    @Override
    public void onError(Throwable t) {
        log.error("Error while streaming {}", t.getMessage());
        t.printStackTrace();
    }
}
