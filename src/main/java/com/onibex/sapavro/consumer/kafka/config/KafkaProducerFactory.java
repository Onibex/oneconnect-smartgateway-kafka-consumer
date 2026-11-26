/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.config;


import com.onibex.sapavro.consumer.kafka.config.enums.DeploymentEnum;
import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class KafkaProducerFactory {

    private KafkaPropertiesConfig kafkaProperties;
    private DeploymentEnum deploymentEnum;

    @Autowired
    KafkaProducerFactory(KafkaPropertiesConfig kafkaProperties){
        this.kafkaProperties=kafkaProperties;
    }

    @Bean
    public KafkaProducer<GenericRecord, GenericRecord> producer(){
        Properties properties = new Properties();
        generateProperties(properties);
        KafkaProducer<GenericRecord, GenericRecord> producer = new KafkaProducer<>(properties);
        return producer;
    }

    @Bean
    public KafkaProducer<String, String> producerError(){
        Properties properties = new Properties();
        generateProperties(properties);
        KafkaProducer<String, String> producer = new KafkaProducer<>(properties);
        return producer;
    }

    private void generateProperties(Properties properties){
        properties.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapaddress());
        properties.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class.getName());
        properties.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class.getName());
        properties.setProperty(ProducerConfig.MAX_REQUEST_SIZE_CONFIG, kafkaProperties.getTopicmessagesize());
        properties.setProperty("schema.registry.url", kafkaProperties.getSchemaregistryurl());
        if(kafkaProperties.getDeploymenttype().equalsIgnoreCase(deploymentEnum.ONPREMISE.name())){
            onPremiseProperties(properties);
        }
        else if(kafkaProperties.getDeploymenttype().equalsIgnoreCase(deploymentEnum.CLOUD.name())){
            cloudProperties(properties);
        }
    }

    private void onPremiseProperties(Properties properties){
        if(kafkaProperties.getSecurityprotocol().equalsIgnoreCase("NO_SECURITY")){
            return;
        }else{
            properties.setProperty("security.protocol", kafkaProperties.getSecurityprotocol());
            properties.setProperty("sasl.jaas.config", "org.apache.kafka.common.security.plain.PlainLoginModule required username='"+kafkaProperties.getSasluser()+"' "+"password='"+kafkaProperties.getSaslpassword()+"';");
            properties.setProperty("sasl.mechanism", kafkaProperties.getSaslmechanism());
            properties.setProperty("client.dns.lookup", kafkaProperties.getClientdnslookup());
        }
    }

    private void cloudProperties(Properties properties){
        properties.setProperty("security.protocol", "SASL_SSL");
        properties.setProperty("sasl.jaas.config", "org.apache.kafka.common.security.plain.PlainLoginModule required username='"+kafkaProperties.getSasluser()+"' "+"password='"+kafkaProperties.getSaslpassword()+"';");
        properties.setProperty("sasl.mechanism", kafkaProperties.getSaslmechanism());
        properties.setProperty("client.dns.lookup", kafkaProperties.getClientdnslookup());
        properties.setProperty("basic.auth.credentials.source",kafkaProperties.getSchemauser());
        properties.setProperty("basic.auth.user.info", kafkaProperties.getSchemapassword());
    }
}
