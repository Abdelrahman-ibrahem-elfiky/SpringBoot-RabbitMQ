package com.example.rabbitmq_demo.consumer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqConsumer {

    private final static Logger LOGGER= LoggerFactory.getLogger(RabbitMqConsumer.class);


    @RabbitListener(queues ="${rabbitmq.queue.name}")
    public void listenerMessage(String message){

        LOGGER.info(String.format("message from queue: %s",message));

    }
}
