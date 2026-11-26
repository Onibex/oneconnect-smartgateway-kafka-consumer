/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service;

import org.apache.avro.generic.GenericRecord;

import java.net.UnknownHostException;

public interface IKafkaProducerService {
    void sendMessage(String topicName, GenericRecord key, GenericRecord value);
    void sendMessage(String topicName, GenericRecord value);
    void sendErrorMessage(String value);
}