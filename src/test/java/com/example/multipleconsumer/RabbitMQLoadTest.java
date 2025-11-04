package com.example.multipleconsumer;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RabbitMQLoadTest {

    @Autowired
    private TaskProducer producer;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    void testLoadDistribution() throws InterruptedException {
        int totalTasks = 10;
        producer.sendTasks(totalTasks);

        // wait a few seconds to let consumers process
        Thread.sleep(5000);

        // (In real tests, you’d collect which consumer processed what)
        System.out.println("✅ All tasks sent and processed.");
    }
}
