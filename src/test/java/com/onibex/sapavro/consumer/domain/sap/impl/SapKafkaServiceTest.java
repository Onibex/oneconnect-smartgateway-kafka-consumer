/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.impl;

import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.kafka.apis.apiconnect.ApiConnect;
import com.onibex.sapavro.consumer.kafka.apis.apiconnect.dto.CreateSinkConnectorRequest;
import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;
import com.onibex.sapavro.consumer.kafka.service.IKafkaProducerService;
import com.onibex.sapavro.consumer.kafka.service.IKafkaTopicService;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaErrorHelper;
import com.onibex.sapavro.consumer.kafka.state.State;
import org.apache.avro.generic.GenericRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class SapKafkaServiceTest {

    @Mock
    private IKafkaProducerService kafkaProducerService;

    @Mock
    private SapServicePropertiesConfig properties;

    @Mock
    private KafkaPropertiesConfig kafkaProperties;

    @Mock
    private IKafkaTopicService kafkaTopicService;

    @Mock
    private State state;

    @Mock
    private ApiConnect apiConnect;

    @Mock
    private KafkaErrorHelper kafkaErrorHelper;

    @InjectMocks
    private SapKafkaService sapKafkaService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Simular valores de configuración por defecto
        when(properties.getClient()).thenReturn("test_client");
        when(properties.getEnvironment()).thenReturn("test_environment");
        when(properties.getUseprefix()).thenReturn("ENABLE");
    }

    @Test
    public void testSendMessage() {
        GenericRecord key = mock(GenericRecord.class);
        GenericRecord value = mock(GenericRecord.class);
        String topicName = "test-topic";

        sapKafkaService.sendMessage(topicName, key, value);

        verify(kafkaProducerService, times(1)).sendMessage(topicName, key, value);
    }

    @Test
    public void testCreateTopic_TopicNotProcessed() {
        String topicName = "test-topic";
        when(state.checkTopics(topicName)).thenReturn(false);

        sapKafkaService.createTopic(topicName);

        verify(kafkaTopicService, times(1)).createTopic(topicName);
    }

    @Test
    public void testCreateTopic_TopicAlreadyProcessed() {
        String topicName = "test-topic";
        when(state.checkTopics(topicName)).thenReturn(true);

        sapKafkaService.createTopic(topicName);

        verify(kafkaTopicService, never()).createTopic(topicName);
    }

    @Test
    public void testCreateSinkConnector_SinkAlreadyProcessed() {
        String topicName = "test-topic";
        String keyField = "keyField";
        when(state.checkSinks(topicName)).thenReturn(true);

        sapKafkaService.createSinkConnector(topicName, keyField);

        verify(apiConnect, never()).createSinkConnector(any(CreateSinkConnectorRequest.class));
    }

    @Test
    public void testSaveErrorData() {
        String errorData = "Error occurred";
        String expectedTopic = "test_client_test_environment_PROCESSING_ERRORS";

        when(kafkaErrorHelper.createErrorMessage(errorData, errorData)).thenReturn(errorData);

        sapKafkaService.saveErrorData(errorData, errorData);

        verify(kafkaErrorHelper, times(1)).createErrorTopic();
        verify(kafkaProducerService, times(1)).sendErrorMessage(errorData);
    }
}
