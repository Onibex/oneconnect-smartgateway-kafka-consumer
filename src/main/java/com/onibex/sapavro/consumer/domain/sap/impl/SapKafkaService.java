/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.impl;

import com.onibex.sapavro.consumer.domain.sap.ISapKafkaService;
import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.kafka.apis.apiconnect.ApiConnect;
import com.onibex.sapavro.consumer.kafka.apis.apiconnect.dto.CreateSinkConnectorRequest;
import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;
import com.onibex.sapavro.consumer.kafka.service.IKafkaProducerService;
import com.onibex.sapavro.consumer.kafka.service.IKafkaTopicService;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaErrorHelper;
import com.onibex.sapavro.consumer.kafka.state.State;
import org.apache.avro.generic.GenericRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SapKafkaService implements ISapKafkaService {

    Logger log = LoggerFactory.getLogger(SapKafkaService.class);
    private final IKafkaProducerService kafkaProducerService;
    private final SapServicePropertiesConfig properties;
    private final KafkaPropertiesConfig kafkaProperties;
    private final IKafkaTopicService kafkaTopicService;
    private final State state;
    private final ApiConnect apiConnect;
    private final KafkaErrorHelper kafkaErrorHelper;

    /**
     * Constructor for SapKafkaService.
     *  @param kafkaProducerService Service for sending messages to Kafka topics.
     * @param properties           SAP service configuration properties.
     * @param kafkaTopicService    Service for creating Kafka topics.
     * @param kafkaProperties      Kafka configuration properties.
     * @param state                State management service for tracking topics and sinks.
     * @param apiConnect           API Connect service for managing Kafka sink connectors.
     * @param kafkaErrorHelper
     */
    @Autowired
    SapKafkaService(IKafkaProducerService kafkaProducerService, SapServicePropertiesConfig properties,
                    IKafkaTopicService kafkaTopicService, KafkaPropertiesConfig kafkaProperties,
                    State state, ApiConnect apiConnect, KafkaErrorHelper kafkaErrorHelper) {
        this.kafkaProducerService = kafkaProducerService;
        this.properties = properties;
        this.kafkaTopicService = kafkaTopicService;
        this.kafkaProperties = kafkaProperties;
        this.state = state;
        this.apiConnect = apiConnect;
        this.kafkaErrorHelper = kafkaErrorHelper;
    }

    /**
     * Sends a message to a Kafka topic.
     *
     * @param topicName The name of the Kafka topic.
     * @param key       The key of the message (GenericRecord).
     * @param value     The value of the message (GenericRecord).
     */
    public void sendMessage(String topicName, GenericRecord key, GenericRecord value) {
        kafkaProducerService.sendMessage(topicName, key, value);
    }

    /**
     * Creates a Kafka topic if it doesn't already exist.
     *
     * @param topicName The name of the Kafka topic to create.
     */
    public void createTopic(String topicName) {
        Boolean isProcessed = state.checkTopics(topicName);
        if (!isProcessed) {
            kafkaTopicService.createTopic(topicName);
        }
    }

    /**
     * Creates a sink connector for a Kafka topic, allowing the topic's data to be processed.
     *
     * @param topicName The name of the Kafka topic.
     * @param keyField  The key field used for the sink connector.
     */
    public void createSinkConnector(String topicName, String keyField) {
        Boolean isProcessed = state.checkSinks(topicName);
        if (!isProcessed) {
            CreateSinkConnectorRequest request = new CreateSinkConnectorRequest(topicName, keyField, kafkaProperties);
            apiConnect.createSinkConnector(request);
        }
    }

    /**
     * Sends error data to a Kafka error topic.
     *
     * @param data The error data to send.
     */
    public void saveErrorData(String data, String error) {
        log.debug("-->Sending record");
        kafkaErrorHelper.createErrorTopic();
        kafkaProducerService.sendErrorMessage(kafkaErrorHelper.createErrorMessage(data, error));
    }


}
