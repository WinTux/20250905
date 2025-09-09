package com.wintux;

import com.launchdarkly.eventsource.MessageEvent;
import com.launchdarkly.eventsource.background.BackgroundEventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;

public class CambiosWikimediaHandler implements BackgroundEventHandler {
    private KafkaTemplate<String,String> kafkaTemplate;
    private String topic;
    private static final Logger logger = LoggerFactory.getLogger(CambiosWikimediaHandler.class);

    public CambiosWikimediaHandler(String topic, KafkaTemplate<String, String> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void onOpen() throws Exception {

    }

    @Override
    public void onClosed() throws Exception {

    }

    @Override
    public void onMessage(String s, MessageEvent messageEvent) throws Exception {
        logger.info(String.format("Dato de messageEvent (onMessage): %s", messageEvent.getData()));
        kafkaTemplate.send(topic, messageEvent.getData());
    }

    @Override
    public void onComment(String s) throws Exception {

    }

    @Override
    public void onError(Throwable throwable) {
        logger.info(String.format("Error durante ejecución de handler: %s", throwable.getStackTrace()));
    }
}
