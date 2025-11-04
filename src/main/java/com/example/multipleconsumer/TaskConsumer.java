package com.example.multipleconsumer;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TaskConsumer {

    private final String workerName;

    // multiple instance can f
    public TaskConsumer(@Value("${worker.name}") String workerName) {
        this.workerName = workerName;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receive(String message) throws InterruptedException {
        System.out.println(" [" + workerName + "] Received: " + message);
        Thread.sleep(500); // simulate processing time
    }
}
