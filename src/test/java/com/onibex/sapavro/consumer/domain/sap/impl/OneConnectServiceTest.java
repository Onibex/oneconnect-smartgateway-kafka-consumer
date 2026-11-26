/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.impl;

import com.google.gson.Gson;
import com.onibex.sapavro.consumer.domain.sap.ISapKafkaService;
import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.domain.sap.dto.*;
import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;
import com.onibex.sapavro.consumer.kafka.config.enums.DeploymentEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OneConnectServiceTest {

    @Mock
    private SapServicePropertiesConfig properties;

    @Mock
    private ISapKafkaService sapKafkaService;

    @Mock
    private SapKafkaParser sapKafkaParser;

    @Mock
    private KafkaPropertiesConfig kafkaPropertiesConfig;

    @Mock
    private Logger log;

    private OneConnectService oneConnectService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        oneConnectService = new OneConnectService(properties, sapKafkaService, sapKafkaParser, kafkaPropertiesConfig);
    }

    @Test
    public void testProcessDataError() {
        String errorData = "error_data";
        Exception error = new Exception("error_msg");
        // Call the method to test
        oneConnectService.processDataError(errorData,error);

        // Verify that saveErrorData is called with the correct data
        verify(sapKafkaService, times(1)).saveErrorData(errorData,error.getMessage());
    }

    @Test
    public void testTopicNameProvider() {
        // Set up the mock properties
        when(properties.getClient()).thenReturn("test_client");
        when(properties.getEnvironment()).thenReturn("test_env");
        when(properties.getUseprefix()).thenReturn("ENABLE");  // <<--- 🔧 Esto arregla el NPE

        // Set up the mock OneConnectRequest
        OneConnectRequest oneConnectRequest = mock(OneConnectRequest.class);
        OneConnect oneConnect = mock(OneConnect.class);
        OneConnectProperties oneConnectProperties = mock(OneConnectProperties.class);
        OneConnectBody oneConnectBody = mock(OneConnectBody.class);

        when(oneConnectRequest.getOneconnect()).thenReturn(oneConnect);
        when(oneConnect.getProperties()).thenReturn(oneConnectProperties);
        when(oneConnect.getBody()).thenReturn(oneConnectBody);

        // Test case 1: When message type is "kdoc"
        when(oneConnectProperties.getMessageType()).thenReturn("kdoc");
        when(oneConnectProperties.getEntity()).thenReturn("test_process");

        String topicName = oneConnectService.topicNameProvider(oneConnectRequest);
        String expectedTopicName = "test_client_test_env_test_process";
        assertEquals(expectedTopicName, topicName);

        // Test case 2: When message type is not "kdoc"
        when(oneConnectProperties.getMessageType()).thenReturn("other_type");
        when(oneConnectBody.getTable()).thenReturn("test_table");

        topicName = oneConnectService.topicNameProvider(oneConnectRequest);
        expectedTopicName = "test_client_test_env_test_table";
        assertEquals(expectedTopicName, topicName);
    }


}
