/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service.helper;

import com.onibex.sapavro.consumer.domain.sap.config.SapServicePropertiesConfig;
import com.onibex.sapavro.consumer.kafka.service.impl.KafkaTopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class KafkaErrorHelper {

    private final SapServicePropertiesConfig sapServicePropertiesConfig;
    private final KafkaTopicService kafkaTopicService;

    @Autowired
    public KafkaErrorHelper(SapServicePropertiesConfig sapServicePropertiesConfig, KafkaTopicService kafkaTopicService) {
        this.sapServicePropertiesConfig = sapServicePropertiesConfig;
        this.kafkaTopicService = kafkaTopicService;
    }

    /**
     * Crea un mensaje de error con los datos del intento de envío
     */
    public String createErrorMessage(String data, String error) {
        return String.format(
                "Failed to send message\nError: %s\nData: %s",
                error,
                data
        );
    }



    /**
     * Constructs the name of the Kafka error topic.
     *
     * @return The name of the error topic.
     */
    public String topicNameError() {
        String baseString = "";
        if(sapServicePropertiesConfig.getUseprefix().equalsIgnoreCase("ENABLE")){
            baseString = sapServicePropertiesConfig.getClient() + "_" + sapServicePropertiesConfig.getEnvironment() + "_";
        }
        return baseString + "PROCESSING" + "_" + "ERRORS";
    }

    public void createErrorTopic(){
        this.kafkaTopicService.createTopic(topicNameError());
    };


}
