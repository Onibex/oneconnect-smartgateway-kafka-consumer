/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.config;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class KafkaConsumerFactoryTest {

    @Mock
    private KafkaPropertiesConfig mockKafkaProperties;

    private KafkaConsumerFactory kafkaConsumerFactory;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        kafkaConsumerFactory = new KafkaConsumerFactory(mockKafkaProperties);
    }

    /*@Test
    public void testConsumerCreation() {
        // Mock the properties
        String bootstrapAddress = "localhost:9092";
        String groupId = "test-group";
        when(mockKafkaProperties.getBootstrapaddress()).thenReturn(bootstrapAddress);
        when(mockKafkaProperties.getGroupid()).thenReturn(groupId);

        // Create the consumer
        KafkaConsumer<String, String> consumer = kafkaConsumerFactory.consumer();

        // Verify the consumer properties
        Properties config = consumer;
        assertEquals(bootstrapAddress, config.getProperty(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG));
        assertEquals(StringDeserializer.class.getName(), config.getProperty(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG));
        assertEquals(StringDeserializer.class.getName(), config.getProperty(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG));
        assertEquals(groupId, config.getProperty(ConsumerConfig.GROUP_ID_CONFIG));
        assertEquals("earliest", config.getProperty(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG));
    }*/
}
