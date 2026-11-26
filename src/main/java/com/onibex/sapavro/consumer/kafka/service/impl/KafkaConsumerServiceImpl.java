/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service.impl;

import com.google.gson.Gson;
import com.onibex.sapavro.consumer.domain.sap.IOneConnectService;
import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnect;
import com.onibex.sapavro.consumer.kafka.config.KafkaConsumerFactory;
import com.onibex.sapavro.consumer.kafka.service.IKafkaConsumerService;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaMetricsHelper;
import jakarta.annotation.PostConstruct;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.errors.WakeupException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class KafkaConsumerServiceImpl implements IKafkaConsumerService {
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    Logger log = LoggerFactory.getLogger(KafkaConsumerServiceImpl.class);
    private KafkaConsumerFactory consumerFactory;
    private IOneConnectService oneConnectService;
    private SapServicePropertiesConfig sapServicePropertiesConfig;
    private KafkaConsumer consumer;

    @Autowired
    KafkaConsumerServiceImpl(KafkaConsumerFactory consumerFactory, IOneConnectService oneConnectService,
                             SapServicePropertiesConfig sapServicePropertiesConfig){
        this.consumerFactory=consumerFactory;
        this.oneConnectService=oneConnectService;
        this.sapServicePropertiesConfig=sapServicePropertiesConfig;
        this.consumer = consumerFactory.consumer();
        this.initConsumer();
    }
    private void initConsumer(){
        consumer.subscribe(Arrays.asList(sapServicePropertiesConfig.getClient() + "_" + sapServicePropertiesConfig.getEnvironment() + "_" + sapServicePropertiesConfig.getRegexsource()));
    }

    @Scheduled(fixedRateString = "${consumer.fixedrate.polltopic}")
    public void consumerFactory() {
        if (!isRunning.getAndSet(true)) {
            String topicName = "consumerFactory";
            Long offset = 0L;
            Integer partition = 0;
            String recordValue = "";

            try {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<String, String> record : records) {
                    log.debug("--> Kafka message received, processing...");
                    topicName = record.topic();
                    partition = record.partition();
                    offset = record.offset();
                    recordValue = record.value();

                    try {
                        oneConnectService.processOneConnectRequest(recordValue);
                        KafkaMetricsHelper.updateBasicTopicMetric(true, topicName);
                    } catch (Exception innerEx) {
                        log.error("Error processing record, will send to error topic, errorType={}, cause={}, stackTrace={}",
                                innerEx.getClass().getSimpleName(), innerEx.getMessage(), stackTraceToString(innerEx), innerEx);
                        KafkaMetricsHelper.updateBasicTopicMetric(false, topicName);
                        oneConnectService.processDataError(recordValue, innerEx);
                    }
                }
            } catch (Exception ex) {
                log.error("Unhandled exception in consumerFactory at partition:{} offset:{}, errorType={}, cause={}, stackTrace={}",
                        partition, offset, ex.getClass().getSimpleName(), ex.getMessage(), stackTraceToString(ex), ex);
                KafkaMetricsHelper.updateBasicTopicMetric(false, topicName);
                oneConnectService.processDataError(recordValue, ex);
            } finally {
                isRunning.set(false);
            }
        } else {
            log.debug("Skipping this poll cycle because previous is still running");
        }
    }


    public void shutdown() {
        consumer.wakeup();
    }

    @PostConstruct
    private void init(){
        addShutdownHook();
    }

    private void addShutdownHook(){
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            @Override
            public void run() {
                shutdown();
            }
        }));
    }

    /**
     * Converts an exception's stack trace to a string, truncated to 2000 chars
     * to fit within the message column limit (VARCHAR 10000).
     */
    private static String stackTraceToString(Exception e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        String full = sw.toString();
        return full.length() > 2000 ? full.substring(0, 2000) + "..." : full;
    }

}