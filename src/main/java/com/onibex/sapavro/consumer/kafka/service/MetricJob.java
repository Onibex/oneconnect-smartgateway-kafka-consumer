/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service;

import com.onibex.sapavro.consumer.kafka.config.enums.FlagEnum;
import com.onibex.sapavro.consumer.kafka.service.helper.DtoTopicMetrics;
import com.onibex.sapavro.consumer.kafka.service.helper.KafkaMetricsHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class MetricJob {
    private static Logger log = LoggerFactory.getLogger(MetricJob.class);

    @Value("${oneconnect.metrics.url}")
    private String apiUrl;
    @Value("${oneconnect.workspace.id}")
    private String workspaceId;
    @Value("${oneconnect.softsecuritytoken}")
    private String softSecurityToken;
    @Value("${oneconnect.flag.metrics}")
    private String flagMetrics;

    public void scheduleFixedRateTask() {
        List<DtoTopicMetrics> dtoTopicMetricsList = new ArrayList<>();
        if(flagMetrics.equals(FlagEnum.ENABLE.name())){
            try{
                String url = apiUrl;
                RestTemplate restTemplate = new RestTemplate();
                // Configurar encabezados de la solicitud
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.setBearerAuth(softSecurityToken);
                dtoTopicMetricsList =
                        KafkaMetricsHelper.retrieveTopicMetricList(workspaceId);
                // se puede agregar una validacion para que no envie las metricas vacias
                HttpEntity<List<DtoTopicMetrics>> requestEntity =
                        new HttpEntity<>(dtoTopicMetricsList, headers);
                ResponseEntity<Void> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, Void.class);

                if(responseEntity.getStatusCode().value()>=200 && responseEntity.getStatusCode().value()<205){
                    log.debug("ok");
                } else {
                    log.warn("Disconnected from metrics");
                    KafkaMetricsHelper.rollback(dtoTopicMetricsList);
                }


            }catch (Exception e){
                log.warn("Disconnected from metrics");
                KafkaMetricsHelper.rollback(dtoTopicMetricsList);
                e.printStackTrace();
            }
        } else {
            log.debug("Send metrics is disable");
        }
    }
}
