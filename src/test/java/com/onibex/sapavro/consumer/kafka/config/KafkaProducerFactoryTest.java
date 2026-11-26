/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.config;

import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class KafkaProducerFactoryTest {

    @Mock
    private KafkaPropertiesConfig mockKafkaProperties;

    private KafkaProducerFactory kafkaProducerFactory;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        kafkaProducerFactory = new KafkaProducerFactory(mockKafkaProperties);
    }
/*
    @Test
    public void testProducerCreation() {
        // Mock the properties
        String bootstrapAddress = "localhost:9092";
        String topicMessageSize = "1000000";
        String schemaRegistryUrl = "http://localhost:8081";
        when(mockKafkaProperties.getBootstrapaddress()).thenReturn(bootstrapAddress);
        when(mockKafkaProperties.getTopicmessagesize()).thenReturn(topicMessageSize);
        when(mockKafkaProperties.getSchemaregistryurl()).thenReturn(schemaRegistryUrl);

        // Create the producer
        KafkaProducer<GenericRecord, GenericRecord> producer = kafkaProducerFactory.producer();

        // Verify the producer properties
        Properties config = producer.properties();
        assertEquals(bootstrapAddress, config.getProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG));
        assertEquals(KafkaAvroSerializer.class.getName(), config.getProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG));
        assertEquals(KafkaAvroSerializer.class.getName(), config.getProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG));
        assertEquals(topicMessageSize, config.getProperty(ProducerConfig.MAX_REQUEST_SIZE_CONFIG));
        assertEquals(schemaRegistryUrl, config.getProperty("schema.registry.url"));
    }*/
}
