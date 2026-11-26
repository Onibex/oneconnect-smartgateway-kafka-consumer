/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

import com.google.gson.JsonObject;

import java.util.List;
import java.util.stream.Collectors;

public class OneConnectBody {

    private String table;
    private List<JsonObject> data;

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    public List<JsonObject> getData() {
        return data;
    }

    public void setData(List<JsonObject> data) {
        this.data = data;
    }

    /**
     * Special characters should be cleaned from Saptable because avro has ilegal characters that sometimes are send
     * from sap like "/"
     */
    public void cleanData() {
        this.data = this.getData().stream()
                .map(this::cleanJson)
                .collect(Collectors.toList());
    }

    /**
     * Special characters should be cleaned from Saptable because avro has ilegal characters that sometimes are send
     * from sap like "/"
     */
    private JsonObject cleanJson(JsonObject jsonObject) {
        JsonObject cleanedJsonObject = new JsonObject();
        jsonObject.entrySet().forEach(entry -> {
            String cleanedKey = entry.getKey().replaceAll("/", "_");
            cleanedJsonObject.add(cleanedKey, entry.getValue());
        });
        return cleanedJsonObject;
    }


}
