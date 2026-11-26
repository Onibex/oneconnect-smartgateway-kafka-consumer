/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service.impl;

import com.onibex.sapavro.consumer.kafka.config.KafkaProducerFactory;
import com.onibex.sapavro.consumer.kafka.service.IKafkaProducerService;
import com.onibex.sapavro.consumer.kafka.service.ScheduleTask;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaErrorHelper;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaMetricsHelper;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.Future;

@Service
public class KafkaProducerServiceImpl implements IKafkaProducerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaProducerServiceImpl.class);

    private final KafkaProducerFactory kafkaProducerFactory;
    private final KafkaErrorHelper kafkaErrorHelper;
    private ScheduleTask scheduleTask;

    @Autowired
    public KafkaProducerServiceImpl(KafkaProducerFactory kafkaProducerFactory, ScheduleTask scheduleTask,
                                    KafkaErrorHelper KafkaErrorHelper) {
        this.kafkaProducerFactory = kafkaProducerFactory;
        this.scheduleTask = scheduleTask;
        this.kafkaErrorHelper = KafkaErrorHelper;
    }

    public void sendMessage(String topicName, GenericRecord key, GenericRecord value) {
        final ProducerRecord<GenericRecord, GenericRecord> record =
                new ProducerRecord<>(topicName, key, value);

        log.debug("--> Sending async to topic={}, key={}, value={}", record.topic(), record.key(), record.value());

        try {
            Producer<GenericRecord, GenericRecord> producer = kafkaProducerFactory.producer();

            // ASÍNCRONO: no llamamos a .get()
            producer.send(record, (metadata, exception) -> {
                if (exception != null) {
                    // Falló el envío (timeout, retriable/non-retriable, etc.)
                    handleErrorCallback(topicName, record, exception);
                } else {
                    // Envío exitoso
                    handleSuccessCallback(topicName, metadata);
                }
            });

            // No cierres ni hagas flush aquí; deja que el ciclo de vida del producer lo maneje el contenedor
        } catch (Exception e) {
            // Errores inmediatos antes de enviar (por ejemplo, serialización)
            handleErrorCallback(topicName, record, e);
        }
    }

    public void sendMessage(String topicName, GenericRecord value) {
        final ProducerRecord<GenericRecord, GenericRecord> record =
                new ProducerRecord<>(topicName, value);
        log.debug("--> Sending async to topic={}, key={}, value={}", record.topic(), record.key(), record.value());
        try {
            Producer<GenericRecord, GenericRecord> producer = kafkaProducerFactory.producer();

            // ASÍNCRONO: no llamamos a .get()
            producer.send(record, (metadata, exception) -> {
                if (exception != null) {
                    // Falló el envío (timeout, retriable/non-retriable, etc.)
                    handleErrorCallback(topicName, record, exception);
                } else {
                    // Envío exitoso
                    handleSuccessCallback(topicName, metadata);
                }
            });

            // No cierres ni hagas flush aquí; deja que el ciclo de vida del producer lo maneje el contenedor
        } catch (Exception e) {
            // Errores inmediatos antes de enviar (por ejemplo, serialización)
            handleErrorCallback(topicName, record, e);
        }
    }

    public void sendErrorMessage(String value) {
        kafkaErrorHelper.createErrorTopic();
        final ProducerRecord<String, String> producerRecord = new ProducerRecord<>(kafkaErrorHelper.topicNameError(), value);
        log.debug("-->Sending Record to topic={}, value={}", producerRecord.topic(), producerRecord.value());
        try {
            Producer<String, String> producer = kafkaProducerFactory.producerError();
            producer.send(producerRecord);
        } catch (Exception e) {
            log.error("-->Critical Error: Failed to send error message to topic={}, value={}, errorType={}, cause={}, stackTrace={}",
                    producerRecord.topic(), producerRecord.value(),
                    e.getClass().getSimpleName(), e.getMessage(), stackTraceToString(e), e);
        }
    }

    /**
     * Callback reutilizable para manejar éxitos en el envío
     */
    private void handleSuccessCallback(String topicName, RecordMetadata metadata) {
        KafkaMetricsHelper.updateBasicTopicMetric(true, topicName);
        log.debug("-->Message sent successfully to topic={}, partition={}, offset={}",
                metadata.topic(), metadata.partition(), metadata.offset());
    }

    /**
     * Callback reutilizable para manejar errores en el envío
     */
    private void handleErrorCallback(String topicName, ProducerRecord<?, ?> producerRecord, Exception error) {
        KafkaMetricsHelper.updateBasicTopicMetric(false, topicName);
        log.error("-->Error Sending Record to topic={}, key={}, value={}, errorType={}, cause={}, stackTrace={}",
                producerRecord.topic(), producerRecord.key(), producerRecord.value(),
                error.getClass().getSimpleName(), error.getMessage(), stackTraceToString(error), error);
        String errorMessage = kafkaErrorHelper.createErrorMessage(
                String.valueOf(producerRecord.value()),
                error.getMessage()
        );
        sendErrorMessage(errorMessage);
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