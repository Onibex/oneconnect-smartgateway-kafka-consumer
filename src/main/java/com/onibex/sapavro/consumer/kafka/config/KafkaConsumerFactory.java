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
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;


@Configuration
public class KafkaConsumerFactory {

    private KafkaPropertiesConfig kafkaProperties;
    private DeploymentEnum deploymentEnum;

    @Autowired
    KafkaConsumerFactory(KafkaPropertiesConfig kafkaProperties){
        this.kafkaProperties=kafkaProperties;
    }

    @Bean
    public KafkaConsumer<String, String> consumer() {
        Properties properties = new Properties();
        generateProperties(properties);
        KafkaConsumer<String, String> consumer = new KafkaConsumer<> (properties);
        return consumer;
    }

    private void generateProperties(Properties properties){
        properties.setProperty(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProperties.getBootstrapaddress());
        properties.setProperty(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.GROUP_ID_CONFIG, kafkaProperties.getGroupid());
        properties.setProperty(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        properties.setProperty(ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG, "600000");
        properties.setProperty(ConsumerConfig.CLIENT_ID_CONFIG,kafkaProperties.getClientid());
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
        }    }

    private void cloudProperties(Properties properties){
        properties.setProperty("security.protocol", "SASL_SSL");
        properties.setProperty("sasl.jaas.config", "org.apache.kafka.common.security.plain.PlainLoginModule required username='"+kafkaProperties.getSasluser()+"' "+"password='"+kafkaProperties.getSaslpassword()+"';");
        properties.setProperty("sasl.mechanism", kafkaProperties.getSaslmechanism());
        properties.setProperty("client.dns.lookup", kafkaProperties.getClientdnslookup());
    }


}