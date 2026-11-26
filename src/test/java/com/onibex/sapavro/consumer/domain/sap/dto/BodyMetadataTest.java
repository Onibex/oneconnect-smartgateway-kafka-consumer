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
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BodyMetadataTest {

    private BodyMetadata bodyMetadata;

    @BeforeEach
    public void setUp() {
        bodyMetadata = new BodyMetadata();
    }

    @Test
    public void testGetFieldname_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getFieldname());
    }

    @Test
    public void testSetFieldname_ShouldSetValueCorrectly() {
        String fieldName = "testField";
        bodyMetadata.setFieldname(fieldName);
        assertEquals(fieldName, bodyMetadata.getFieldname());
    }

    @Test
    public void testGetOffset_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getOffset());
    }

    @Test
    public void testSetOffset_ShouldSetValueCorrectly() {
        bodyMetadata.setOffset("10");
        assertEquals("10", bodyMetadata.getOffset());
    }

    @Test
    public void testGetLength_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getLength());
    }

    @Test
    public void testSetLength_ShouldSetValueCorrectly() {
        bodyMetadata.setLength("5");
        assertEquals("5", bodyMetadata.getLength());
    }

    @Test
    public void testGetType_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getType());
    }

    @Test
    public void testSetType_ShouldSetValueCorrectly() {
        String type = "String";
        bodyMetadata.setType(type);
        assertEquals(type, bodyMetadata.getType());
    }

    @Test
    public void testGetFieldtext_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getFieldtext());
    }

    @Test
    public void testSetFieldtext_ShouldSetValueCorrectly() {
        String fieldText = "Test Field";
        bodyMetadata.setFieldtext(fieldText);
        assertEquals(fieldText, bodyMetadata.getFieldtext());
    }

    @Test
    public void testGetKeyflag_WhenNotSet_ShouldReturnNull() {
        assertNull(bodyMetadata.getKeyflag());
    }

    @Test
    public void testSetKeyflag_ShouldSetValueCorrectly() {
        String keyFlag = "Y";
        bodyMetadata.setKeyflag(keyFlag);
        assertEquals(keyFlag, bodyMetadata.getKeyflag());
    }

    @Test
    public void testCleanFieldName_ShouldReplaceSlashWithUnderscore() {
        bodyMetadata.setFieldname("field/name");
        bodyMetadata.cleanFieldName();
        assertEquals("field_name", bodyMetadata.getFieldname());
    }

    @Test
    public void testCleanFieldName_ShouldNotChangeFieldNameWithoutSlash() {
        bodyMetadata.setFieldname("fieldname");
        bodyMetadata.cleanFieldName();
        assertEquals("fieldname", bodyMetadata.getFieldname());
    }
}
