/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class OneConnectBodyTest {

    private OneConnectBody oneConnectBody;

    @BeforeEach
    public void setUp() {
        oneConnectBody = new OneConnectBody();
    }

    @Test
    public void testGetTable_WhenNotSet_ShouldReturnNull() {
        assertEquals(null, oneConnectBody.getTable());
    }

    @Test
    public void testSetTable_ShouldSetValueCorrectly() {
        String tableName = "testTable";
        oneConnectBody.setTable(tableName);
        assertEquals(tableName, oneConnectBody.getTable());
    }

    @Test
    public void testGetData_WhenNotSet_ShouldReturnNull() {
        assertEquals(null, oneConnectBody.getData());
    }

    @Test
    public void testSetData_ShouldSetValueCorrectly() {
        List<JsonObject> jsonData = new ArrayList<>();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key/", "value");
        jsonData.add(jsonObject);

        oneConnectBody.setData(jsonData);
        assertEquals(jsonData, oneConnectBody.getData());
    }

    @Test
    public void testCleanData_ShouldCleanSpecialCharacters() {
        List<JsonObject> jsonData = new ArrayList<>();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key/", "value");
        jsonData.add(jsonObject);

        oneConnectBody.setData(jsonData);
        oneConnectBody.cleanData();

        List<JsonObject> cleanedData = oneConnectBody.getData();
        assertNotNull(cleanedData);
        assertEquals(1, cleanedData.size());
        assertEquals("value", cleanedData.get(0).get("key_").getAsString());
    }

    @Test
    public void testCleanData_WithMultipleEntries_ShouldCleanAll() {
        List<JsonObject> jsonData = new ArrayList<>();

        JsonObject jsonObject1 = new JsonObject();
        jsonObject1.addProperty("key/1", "value1");
        jsonData.add(jsonObject1);

        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("key/2", "value2");
        jsonData.add(jsonObject2);

        oneConnectBody.setData(jsonData);
        oneConnectBody.cleanData();

        List<JsonObject> cleanedData = oneConnectBody.getData();
        assertNotNull(cleanedData);
        assertEquals(2, cleanedData.size());
        assertEquals("value1", cleanedData.get(0).get("key_1").getAsString());
        assertEquals("value2", cleanedData.get(1).get("key_2").getAsString());
    }

    @Test
    public void testCleanData_EmptyData_ShouldRemainEmpty() {
        oneConnectBody.setData(new ArrayList<>());
        oneConnectBody.cleanData();
        assertNotNull(oneConnectBody.getData());
        assertEquals(0, oneConnectBody.getData().size());
    }
}
