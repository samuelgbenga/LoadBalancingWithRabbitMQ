package com.example.multipleconsumer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class TaskProducer {

    private final RabbitTemplate rabbitTemplate;

    public TaskProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendTasks(int numberOfTasks) {
        for (int i = 1; i <= numberOfTasks; i++) {
            String message = "Task-" + i;
            rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, message);
            System.out.println(" [x] Sent '" + message + "'");
        }
    }
}
