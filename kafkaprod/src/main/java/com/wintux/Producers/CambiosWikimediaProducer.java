package com.wintux.Producers;

import com.launchdarkly.eventsource.EventSource;
import com.launchdarkly.eventsource.background.BackgroundEventHandler;
import com.launchdarkly.eventsource.background.BackgroundEventSource;
import com.wintux.CambiosWikimediaHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.concurrent.TimeUnit;

@Service
public class CambiosWikimediaProducer {
    private static final Logger logger = LoggerFactory.getLogger(CambiosWikimediaProducer.class);
    private KafkaTemplate<String,String> kafkaTemplate;

    public CambiosWikimediaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarMensaje() throws Exception{
        logger.info("Método enviarMensaje en ejecución");
        String topic = "cambios_recientes_de_wikimedia";
        // Para leer datos en tiempo real
        BackgroundEventHandler event = new CambiosWikimediaHandler(topic, kafkaTemplate);
        String url = "https://stream.wikimedia.org/v2/stream/recentchange";
        BackgroundEventSource.Builder builder = new BackgroundEventSource.Builder(event,
                new EventSource.Builder(URI.create(url)));
        BackgroundEventSource eventSource = builder.build();
        eventSource.start();
        TimeUnit.MINUTES.sleep(5);
    }
}
