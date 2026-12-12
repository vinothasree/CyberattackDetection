
package com.cybersecurity;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class App {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   CYBERATTACK DETECTION SYSTEM");
        System.out.println("==================================");

        Properties properties = new Properties();

        properties.put(
            ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
            "localhost:9092"
        );

        properties.put(
            ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
            StringSerializer.class.getName()
        );

        properties.put(
            ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
            StringSerializer.class.getName()
        );

        KafkaProducer<String, String> producer =
            new KafkaProducer<>(properties);

        String topic = "security-logs";

        String[] securityEvents = {
            "LOGIN_SUCCESS: User Arun",
            "LOGIN_FAILED: User Unknown",
            "LOGIN_FAILED: User Unknown",
            "LOGIN_SUCCESS: User Priya",
            "SUSPICIOUS_ACTIVITY: Multiple failed login attempts"
        };

        for (String event : securityEvents) {

            ProducerRecord<String, String> record =
                new ProducerRecord<>(topic, event);

            producer.send(record);

            System.out.println("Sent Event: " + event);
        }

        producer.flush();
        producer.close();

        System.out.println("----------------------------------");
        System.out.println("Security events sent to Kafka!");
    }
}
