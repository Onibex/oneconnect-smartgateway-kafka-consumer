/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.apis.apiconnect.dto;

import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;


public class CreateSinkConnectorRequest {

    private String name;
    private ConfigValueCreateSinkConnector config;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ConfigValueCreateSinkConnector getConfig() {
        return config;
    }

    public void setConfig(ConfigValueCreateSinkConnector config) {
        this.config = config;
    }

    public CreateSinkConnectorRequest(String topicName, String keyFields, KafkaPropertiesConfig properties) {
        this.name = topicName;
        this.config = new ConfigValueCreateSinkConnector(topicName, keyFields,properties);
    }



}
