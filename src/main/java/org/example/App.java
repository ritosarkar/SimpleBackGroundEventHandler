package org.example;

import org.example.streamHandler.WikimediaHandler;
import org.example.streamHandler.WikimediaStreaming;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws InterruptedException {

        WikimediaStreaming wikimediaStreaming=new WikimediaStreaming(new WikimediaHandler());
        wikimediaStreaming.evetStreaming();

    }
}
