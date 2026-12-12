
package com.cybersecurity;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.Producer;
import java.util.Properties;

public class ProducerApp {

    public static void main(String[] args) {

        Properties properties = new Properties();

        properties.put("bootstrap.servers", "localhost:9092");
        properties.put("key.serializer",
                "org.apache.kafka.common.serialization.StringSerializer");
        properties.put("value.serializer",
                "org.apache.kafka.common.serialization.StringSerializer");

        Producer<String, String> producer =
                new KafkaProducer<>(properties);

        String topic = "security-logs";

        String[] events = {
            "LOGIN_SUCCESS: User Arun",
            "LOGIN_FAILED: User Unknown",
            "LOGIN_FAILED: User Unknown",
            "LOGIN_SUCCESS: User Priya",
            "SUSPICIOUS_ACTIVITY: Multiple failed login attempts"
        };

        for (String event : events) {

            producer.send(new ProducerRecord<>(topic, event));

            System.out.println("Sent: " + event);
        }

        producer.flush();
        producer.close();

        System.out.println("All security events sent successfully!");
    }
}
