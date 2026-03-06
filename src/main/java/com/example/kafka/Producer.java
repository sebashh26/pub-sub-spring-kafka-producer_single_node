package com.example.kafka;

import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    private static final Logger logger = LoggerFactory.getLogger(Producer.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.topic.sample}")
    private String topic;

    public void send(String message) throws InterruptedException, ExecutionException, TimeoutException {
        //prueba una sola partición, 
        //kafkaTemplate.send(topic, null, message);//.get(1, TimeUnit.SECONDS);
        //logger.info("sending message='{}' with partition='{}'", message);
        
        //prueba mas particiones
        Random rand = new Random();
        int partitionId = rand.nextInt(3);
        message = message + " :: " + partitionId;
        kafkaTemplate.send(topic, partitionId, null, message).get(1, TimeUnit.SECONDS);
        logger.info("sending message='{}' with partition='{}'", message);
    }
}