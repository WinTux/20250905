package com.wintux.principal.consum;

import com.wintux.principal.Models.RegistroWikimedia;
import com.wintux.principal.Repositories.WikimediaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaDDBBconsumer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaDDBBconsumer.class);
    private WikimediaRepository datosRepo;

    public KafkaDDBBconsumer(WikimediaRepository datosRepo) {
        this.datosRepo = datosRepo;
    }

    @KafkaListener(topics = "cambios_recientes_de_wikimedia",groupId = "miGrupo")
    public void consumir(String mensaje){
        logger.info(String.format("Mensaje recibido en KafkaDDBBconsumer: %s", mensaje));
        RegistroWikimedia registro = new RegistroWikimedia();
        registro.setDatosDeEvento(mensaje);
        datosRepo.save(registro);
    }
}
