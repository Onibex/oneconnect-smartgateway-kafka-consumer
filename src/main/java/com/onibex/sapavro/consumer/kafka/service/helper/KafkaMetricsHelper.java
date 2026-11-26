/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.service.helper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class KafkaMetricsHelper {

    private static ConcurrentHashMap<String, BaseTopicMetrics> topicMetricsMap = new ConcurrentHashMap<>();

    public static void updateBasicTopicMetric(boolean processed, String topicName) {
        topicMetricsMap.compute(topicName, (key, existingMetrics) -> {
            if (existingMetrics == null) {
                existingMetrics = new BaseTopicMetrics();
            }
            if (processed) {
                existingMetrics.setMessageProcessed(existingMetrics.getMessageProcessed()+1);
            } else {
                existingMetrics.setMessageErrors(existingMetrics.getMessageErrors()+1);
            }
            existingMetrics.setLastUpdateDateTs(Calendar.getInstance().getTime());
            return existingMetrics;
        });
    }

    public static synchronized List<DtoTopicMetrics> retrieveTopicMetricList(String workspaceId){
        List<DtoTopicMetrics> dtoTopicMetricsList = new ArrayList<>();
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String todayString = today.format(formatter);

        topicMetricsMap.forEach((topicName, baseTopicMetrics) -> {
            DtoTopicMetrics dtoTopicMetrics = new DtoTopicMetrics();
            dtoTopicMetrics.setTopicName(topicName);
            dtoTopicMetrics.setCreatedDate(todayString);
            dtoTopicMetrics.setWorkspaceId(workspaceId);
            dtoTopicMetrics.setLastUpdateDateTs(baseTopicMetrics.getLastUpdateDateTs());
            dtoTopicMetrics.setMessageProcessed(baseTopicMetrics.getMessageProcessed());
            dtoTopicMetrics.setMessageErrors(baseTopicMetrics.getMessageErrors());

            dtoTopicMetricsList.add(dtoTopicMetrics);
        });
        topicMetricsMap.clear();
       return dtoTopicMetricsList;
    }

    public static synchronized void rollback(List<DtoTopicMetrics> dtoTopicMetricsList){
        dtoTopicMetricsList.forEach(dtoTopicMetrics -> {
            BaseTopicMetrics topicMetrics = new BaseTopicMetrics();
            topicMetrics.setMessageProcessed(dtoTopicMetrics.getMessageProcessed());
            topicMetrics.setMessageErrors(dtoTopicMetrics.getMessageErrors());
            topicMetrics.setLastUpdateDateTs(dtoTopicMetrics.getLastUpdateDateTs());
            topicMetricsMap.put(dtoTopicMetrics.getTopicName(), topicMetrics);
        });
    }
}
