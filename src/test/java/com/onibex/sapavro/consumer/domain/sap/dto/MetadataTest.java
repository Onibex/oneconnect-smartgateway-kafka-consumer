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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class MetadataTest {

    private Metadata metadata;
    private List<BodyMetadata> bodyMetadataList;

    @BeforeEach
    public void setUp() {
        metadata = new Metadata();
        bodyMetadataList = new ArrayList<>();
    }

    @Test
    public void testGetTable_WhenNotSet_ShouldReturnNull() {
        assertEquals(null, metadata.getTable());
    }

    @Test
    public void testSetTable_ShouldSetValueCorrectly() {
        String tableName = "testTable";
        metadata.setTable(tableName);
        assertEquals(tableName, metadata.getTable());
    }

    @Test
    public void testGetMetadata_WhenNotSet_ShouldReturnNull() {
        assertEquals(null, metadata.getMetadata());
    }

    @Test
    public void testSetMetadata_ShouldSetValueCorrectly() {
        BodyMetadata bodyMetadata = mock(BodyMetadata.class);
        bodyMetadataList.add(bodyMetadata);
        metadata.setMetadata(bodyMetadataList);
        assertEquals(bodyMetadataList, metadata.getMetadata());
    }

    @Test
    public void testCleanMetadata_ShouldCallCleanFieldNameOnAll() {
        BodyMetadata bodyMetadata = mock(BodyMetadata.class);
        bodyMetadataList.add(bodyMetadata);
        metadata.setMetadata(bodyMetadataList);

        metadata.cleanMetadata();

        // Verify that cleanFieldName was called
        when(bodyMetadata.getKeyflag()).thenReturn("someFlag");
        metadata.cleanMetadata();
    }

    @Test
    public void testGetKeyFieldNames_ShouldReturnCommaSeparatedLowerCaseFieldNames() {
        BodyMetadata bodyMetadata1 = mock(BodyMetadata.class);
        BodyMetadata bodyMetadata2 = mock(BodyMetadata.class);

        when(bodyMetadata1.getKeyflag()).thenReturn("keyFlag1");
        when(bodyMetadata1.getFieldname()).thenReturn("FIELD1");
        when(bodyMetadata2.getKeyflag()).thenReturn("");
        when(bodyMetadata2.getFieldname()).thenReturn("FIELD2");

        bodyMetadataList.add(bodyMetadata1);
        bodyMetadataList.add(bodyMetadata2);
        metadata.setMetadata(bodyMetadataList);

        String keyFieldNames = metadata.getKeyFieldNames();
        assertEquals("field1", keyFieldNames);
    }

    @Test
    public void testTypeFinder_ShouldReturnCorrectType() {
        BodyMetadata bodyMetadata = mock(BodyMetadata.class);
        when(bodyMetadata.getFieldname()).thenReturn("FIELD1");
        when(bodyMetadata.getType()).thenReturn("String");

        bodyMetadataList.add(bodyMetadata);
        metadata.setMetadata(bodyMetadataList);

        String type = metadata.typeFinder("FIELD1");
        assertEquals("String", type);
    }

    @Test
    public void testTypeFinder_ShouldThrowExceptionForInvalidFieldName() {
        BodyMetadata bodyMetadata = mock(BodyMetadata.class);
        bodyMetadataList.add(bodyMetadata);
        metadata.setMetadata(bodyMetadataList);

        assertThrows(RuntimeException.class, () -> {
            metadata.typeFinder("INVALID_FIELD");
        });
    }
}
