package com.example.rabbitmq_demo.producer;

import com.example.rabbitmq_demo.consumer.RabbitMqConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitmqProducer {

    @Autowired
    private  RabbitTemplate rabbitTemplate;
    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    @Value("${rabbitmq.routing.key}")
    private String routingKey;
    private final static Logger LOGGER= LoggerFactory.getLogger(RabbitMqConsumer.class);

    public void sendMessage(String message) {

        System.out.println("message sent successuflly: "+message);
        rabbitTemplate.convertAndSend(exchange,routingKey,message);

    }

    @EventListener(ApplicationReadyEvent.class)
    public void sendMessageInsideApp() {

        System.out.println("----------------publisher----------------");

        for (int i = 1; i < 11; i++) {
            String message="welcome to RabbitMQ"+i;
            rabbitTemplate.convertAndSend(exchange,routingKey,message);
            //LOGGER.info("send message to queue: %s",message);
            try {
                Thread.sleep(1000); // wait 1 second between messages
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }



    }
}
