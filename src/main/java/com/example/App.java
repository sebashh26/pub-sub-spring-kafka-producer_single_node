package com.example;

import com.example.kafka.Producer;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App implements CommandLineRunner {

    @Autowired
    private Producer producer;
 
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
 
    @Override
    public void run(String... args) throws InterruptedException, ExecutionException, TimeoutException {
        for (int i = 1; i < 60; ++i) {
            String message = "dummy_" + i;
            producer.send(message);
            Thread.sleep(1000);
        }
    }
}