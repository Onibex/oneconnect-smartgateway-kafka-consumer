/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.apis.apiconnect.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.onibex.sapavro.consumer.kafka.config.KafkaPropertiesConfig;

public class ConfigValueCreateSinkConnector {

    @JsonProperty("connector.class")
    private String connectorClass;

    @JsonProperty("tasks.max")
    private String taskMax;

    @JsonProperty("key.converter")
    private String keyConverter;

    @JsonProperty("value.converter")
    private String valueConverter;

    @JsonProperty("topics")
    private String topics;

    @JsonProperty("connection.url")
    private String connectionUrl;

    @JsonProperty("connection.user")
    private String user;

    @JsonProperty("connection.password")
    private String password;

    @JsonProperty("insert.mode")
    private String insertMode;

    @JsonProperty("delete.enabled")
    private String deleteEnabled;

    @JsonProperty("table.name.format")
    private String tableNameFormat;

    @JsonProperty("pk.mode")
    private String pkMode;

    @JsonProperty("pk.fields")
    private String pkFields;

    @JsonProperty("auto.create")
    private String autoCreate;

    @JsonProperty("auto.evolve")
    private String autoEvolve;

    @JsonProperty("value.converter.schema.registry.url")
    private String valueConverterSchemaRegistryUrl;

    @JsonProperty("key.converter.schema.registry.url")
    private String keyConverterSchemaRegistryUrl;

    @JsonProperty("transforms")
    private String transform;

    @JsonProperty("transforms.ExtractTimestamp.type")
    private String extracttimestamp;

    @JsonProperty("transforms.ExtractTimestamp.timestamp.field")
    private String timestampfield;

    @JsonProperty("dialect.name")
    private String dialect;

    public ConfigValueCreateSinkConnector(String topicName, String keyFields, KafkaPropertiesConfig propertiesConfig) {
        this.connectorClass=propertiesConfig.getConnectorclass();
        this.taskMax="1";
        this.topics = topicName;
        this.tableNameFormat = topicName;
        this.pkFields = keyFields;
        this.keyConverter="io.confluent.connect.avro.AvroConverter";
        this.valueConverter="io.confluent.connect.avro.AvroConverter";
        this.connectionUrl= propertiesConfig.getConnecttargetdatabaseurl();
        this.user=propertiesConfig.getDbuser();
        this.password=propertiesConfig.getDbpassword();
        this.insertMode=propertiesConfig.getConnectorinsertmode();
        this.transform=propertiesConfig.getTransform();
        this.extracttimestamp=propertiesConfig.getExtracttimestamp()+"$Value";
        this.timestampfield=propertiesConfig.getTimestampfield();
        this.dialect=propertiesConfig.getDialect();
        this.deleteEnabled="true";
        this.pkMode="record_key";
        this.autoCreate="true";
        this.autoEvolve="true";
        this.valueConverterSchemaRegistryUrl=propertiesConfig.getSchemaregistryurl();
        this.keyConverterSchemaRegistryUrl=propertiesConfig.getSchemaregistryurl();
    }

}
