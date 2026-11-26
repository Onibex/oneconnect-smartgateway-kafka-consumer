/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service.impl;

import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.kafka.config.KafkaConsumerFactory;
import com.onibex.sapavro.consumer.kafka.service.IKafkaConsumerService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.stubbing.Answer;
import org.slf4j.Logger;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.Arrays;

import static org.mockito.Mockito.*;

@SpringBootTest
public class KafkaConsumerServiceImplTest {
/*
    @Mock
    private KafkaConsumerFactory mockConsumerFactory;

    @Mock
    private ISapTablesService mockSapTablesService;

    @Mock
    private SapServicePropertiesConfig mockSapServicePropertiesConfig;

    @Mock
    private KafkaConsumer<String, String> mockConsumer;

    @Mock
    private ConsumerRecords<String, String> mockRecords;

    @Mock
    private ConsumerRecord<String, String> mockRecord;

    @Mock
    private Itable mockItable;

    @Mock
    private Logger mockLogger;

    private KafkaConsumerServiceImpl kafkaConsumerService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        kafkaConsumerService = new KafkaConsumerServiceImpl(mockConsumerFactory, mockSapTablesService, mockSapServicePropertiesConfig);
        kafkaConsumerService.log = mockLogger;

        when(mockConsumerFactory.consumer()).thenReturn(mockConsumer);
        when(mockConsumer.poll(Duration.ofMillis(100))).thenReturn(mockRecords);
        when(mockRecords.iterator()).thenReturn(Arrays.asList(mockRecord).iterator());
        when(mockRecord.value()).thenReturn("sample_json_string");
        when(kafkaConsumerService.jsonToItable("sample_json_string")).thenReturn(mockItable);
    }

    @Test
    public void testConsumerFactory() {
        /*
        doAnswer((Answer<Void>) invocation -> {
            // Simulate processing of a single message
            //kafkaConsumerService.sapTablesService.processITable(mockItable);
            return null;
        }).when(mockConsumer).subscribe(anyList());

        kafkaConsumerService.consumerFactory();

        verify(mockConsumerFactory).consumer();
        verify(mockConsumer).subscribe(anyList());
        verify(mockConsumer, times(1)).poll(Duration.ofMillis(100));
        verify(mockLogger).debug("-->Kafka Messages has been received, Starting to process");
        verify(mockSapTablesService).processITable(mockItable);
    }*/
}
