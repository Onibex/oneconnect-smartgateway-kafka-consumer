/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap;

import org.apache.avro.generic.GenericRecord;

import java.util.List;

public interface ISapKafkaService{
    void sendMessage(String topicName, GenericRecord key, GenericRecord value);
    void saveErrorData(String data, String error);
    void createTopic(String topicName);
    void createSinkConnector(String topicName, String keyField);
}
