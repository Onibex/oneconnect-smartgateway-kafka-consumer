/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.impl;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.google.gson.Gson;
import com.onibex.sapavro.consumer.domain.sap.IOneConnectService;
import com.onibex.sapavro.consumer.domain.sap.ISapKafkaService;
import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.domain.sap.dto.KafkaKeyValuePair;
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnect;
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnectRequest;
import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;
import com.onibex.sapavro.consumer.kafka.config.enums.DeploymentEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OneConnectService implements IOneConnectService {

    Logger log = LoggerFactory.getLogger(OneConnectService.class);

    private final SapServicePropertiesConfig properties;
    private final KafkaPropertiesConfig kafkaPropertiesConfig;
    private final ISapKafkaService sapKafkaService;
    private final SapKafkaParser sapKafkaParser;
    private DeploymentEnum deploymentEnum;

    /**
     * Constructor for OneConnectService.
     *
     * @param properties            SAP service configuration properties.
     * @param sapKafkaService       Kafka service for sending messages.
     * @param sapKafkaParser        Parser service for handling data conversion.
     * @param kafkaPropertiesConfig Kafka configuration properties.
     */
    @Autowired
    OneConnectService(SapServicePropertiesConfig properties, ISapKafkaService sapKafkaService,
                      SapKafkaParser sapKafkaParser, KafkaPropertiesConfig kafkaPropertiesConfig) {
        this.properties = properties;
        this.sapKafkaService = sapKafkaService;
        this.sapKafkaParser = sapKafkaParser;
        this.kafkaPropertiesConfig = kafkaPropertiesConfig;
    }

    /**
     * Processes a raw OneConnect request in JSON format.
     *
     * @param rawOneConnectRequest The raw OneConnect request as a JSON string.
     */
    public void processOneConnectRequest(String rawOneConnectRequest) {
        log.debug("-->Start to process oneconnect");
        Gson gson = new Gson();
        OneConnectRequest oneConnectRequest = gson.fromJson(rawOneConnectRequest, OneConnectRequest.class);
        processOneConnect(oneConnectRequest);
    }

    /**
     * Processes a OneConnect request by parsing it into records and sending them to Kafka.
     *
     * @param oneConnectRequest The OneConnect request object.
     */
    public void processOneConnect(OneConnectRequest oneConnectRequest) {
        String topicName = topicNameProvider(oneConnectRequest);
        List<KafkaKeyValuePair> records = sapKafkaParser.getRecordList(
                oneConnectRequest.getOneconnect().getBody(),
                oneConnectRequest.getOneconnect().getMetadata(),
                oneConnectRequest.getOneconnect().getProperties().getDelete()
        );
        sapKafkaService.createTopic(topicName);
        log.debug("-->Sending records, attempting to send size={}", records.size());
        records.forEach(record -> {
            sapKafkaService.sendMessage(topicName, record.getKey(), record.getValue());
        });

        if (kafkaPropertiesConfig.getDeploymenttype().equalsIgnoreCase(deploymentEnum.ONPREMISE.name())) {
            try {
                log.debug("-->Start to create SinkConnector for table={}", oneConnectRequest.getOneconnect().getBody().getTable());
                sapKafkaService.createSinkConnector(topicName,
                        sapKafkaParser.metadataLocator(oneConnectRequest.getOneconnect().getMetadata(),
                                oneConnectRequest.getOneconnect().getBody().getTable()).getKeyFieldNames());
            } catch (Exception e) {
                log.debug("-->Failed to create SinkConnector for table={} Error={}", oneConnectRequest.getOneconnect().getBody().getTable(), e.getMessage());
            }
        }
    }

    /**
     * Processes and saves error data to a Kafka error topic.
     *
     * @param data The error data to be processed.
     */
    @Override
    public void processDataError(String data, Exception ex) {
        sapKafkaService.saveErrorData(data, ex.getMessage());
    }

    /**
     * Provides the Kafka topic name based on the type of message.
     *
     * @param oneConnectRequest DTO with the information to create the name of the topic.
     * @return The generated Kafka topic name.
     */
    public String topicNameProvider(OneConnectRequest oneConnectRequest) {
        String baseString = "";
        if(properties.getUseprefix().equalsIgnoreCase("ENABLE")){
            baseString = properties.getClient() + "_" + properties.getEnvironment() + "_";
        }
        if(oneConnectRequest.getOneconnect().getProperties().getMessageType().equalsIgnoreCase("kdoc")){
            log.info(baseString + oneConnectRequest.getOneconnect().getProperties().getEntity());
            return baseString + oneConnectRequest.getOneconnect().getProperties().getEntity();
        }else{
            return baseString + oneConnectRequest.getOneconnect().getBody().getTable();
        }
    }


}
