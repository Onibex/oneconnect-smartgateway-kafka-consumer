/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.utils;

import com.google.gson.JsonObject;
import com.onibex.sapavro.consumer.domain.sap.dto.Metadata;
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnectBody;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Component
public class OneConnectProcessor {

    /**
     * This method processes a given LinkedHashMap to recursively transform entries
     * that represent tables with fields "table" and "data" into simpler JSON-like structures.
     *
     * Specifically, it checks each entry in the map to determine if the field is
     * of type "table" based on the provided metadata. If an entry corresponds to a table,
     * it removes the "table" and "data" fields and transforms the content into a list of JSON objects.
     * The method handles nested tables as well, applying the same logic recursively to
     * ensure all tables are converted correctly.
     *
     * @param map         The LinkedHashMap<String, Object> representing the original data structure,
     *                    which may contain nested tables with "table" and "data" fields.
     * @return A LinkedHashMap<String, Object> where all the entries of type "table" have been transformed.
     *         Any entry with the "table" and "data" fields will now appear as a simple list of JSON objects.
     *
     * Example:
     * <pre>
     *   Before:
     *   { "ITEMS": { "table": "ITEMS", "data": [{ "VBELN": "12345" }, { "VBELN": "67890" }] } }
     *
     *   After:
     *   { "ITEMS": [{ "VBELN": "12345" }, { "VBELN": "67890" }] }
     * </pre>
     *
     * The method is recursive, so it will also process nested tables within tables, ensuring the entire structure is transformed.
     *
     * @throws IllegalArgumentException if the provided map or metadata is null.
     */
    public static void processMap(Map<String, Object> map, List<Metadata> metadataList) {
        for (Metadata metadata : metadataList) {
            String tableName = metadata.getTable();

            if (map.containsKey(tableName)) {
                Object tableValue = map.get(tableName);

                if (tableValue instanceof Map) {
                    Map<String, Object> tableMap = (Map<String, Object>) tableValue;

                    // Verifica si la tabla tiene las llaves "table" y "data"
                    if (tableMap.containsKey("table") && tableMap.containsKey("data")) {
                        if (tableName.equals(tableMap.get("table")) && tableMap.get("data") instanceof List) {
                            List<Object> dataList = (List<Object>) tableMap.get("data");
                            map.put(tableName, dataList);

                            // Procesa recursivamente las tablas anidadas
                            for (Object item : dataList) {
                                if (item instanceof Map) {
                                    processMap((Map<String, Object>) item, metadataList);
                                }
                            }
                        }
                    }
                }
            }
        }
    }


}
