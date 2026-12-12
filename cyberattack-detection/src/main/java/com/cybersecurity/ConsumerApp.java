
package com.cybersecurity;

import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Properties;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConsumerApp {

    private static Set<String> savedAlerts = new HashSet<>();

    public static void saveAlert(String username, int count) {

        String sql = "INSERT INTO security_alerts " +
                "(username, alert_type, failed_attempts, description) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, "BRUTE_FORCE_SIMULATION");
            statement.setInt(3, count);
            statement.setString(4,
                    "Repeated failed login attempts detected");

            statement.executeUpdate();

            System.out.println("Alert saved to MySQL!");

        } catch (SQLException e) {

            System.out.println("Could not save alert to MySQL!");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   CYBERATTACK DETECTION SYSTEM");
        System.out.println("==================================");

        Properties properties = new Properties();

        properties.put("bootstrap.servers", "localhost:9092");
        properties.put("group.id", "security-detection-group");
        properties.put("key.deserializer",
                StringDeserializer.class.getName());
        properties.put("value.deserializer",
                StringDeserializer.class.getName());
        properties.put("auto.offset.reset", "earliest");

        KafkaConsumer<String, String> consumer =
                new KafkaConsumer<>(properties);

        consumer.subscribe(
                Collections.singletonList("security-logs"));

        Map<String, Integer> failedAttempts = new HashMap<>();

        System.out.println("Monitoring security events...");

        while (true) {

            ConsumerRecords<String, String> records =
                    consumer.poll(Duration.ofMillis(1000));

            for (ConsumerRecord<String, String> record : records) {

                String event = record.value();

                System.out.println("\nReceived: " + event);

                if (event.startsWith("LOGIN_FAILED: User ")) {

                    String username =
                            event.substring("LOGIN_FAILED: User ".length());

                    int count =
                            failedAttempts.getOrDefault(username, 0) + 1;

                    failedAttempts.put(username, count);

                    System.out.println(
                            "Failed Login Attempts: " + count);

                    if (count >= 2) {

                        System.out.println("!!! SECURITY ALERT !!!");
                        System.out.println(
                                "Suspicious Activity Detected!");
                        System.out.println("User: " + username);
                        System.out.println(
                                "Reason: Repeated failed login attempts");

                        if (savedAlerts.add(username)) {
                            saveAlert(username, count);
                        }
                    }
                }
            }
        }
    }
}

