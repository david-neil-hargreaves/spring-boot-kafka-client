package com.beowulf.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumingService {

    private final static String TOPIC_NAME = "cities";
    private final static String GROUP_ID = "Beowulf";

    private Logger logger = LoggerFactory.getLogger(KafkaConsumingService.class);

    @KafkaListener(topics = TOPIC_NAME, groupId = GROUP_ID)
    public void consumeMessage(String message) {
        logger.info("Kafka message received : {}.", message);
    }

}
