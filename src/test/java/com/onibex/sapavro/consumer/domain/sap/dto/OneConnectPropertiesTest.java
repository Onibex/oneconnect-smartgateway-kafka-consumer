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

public class OneConnectPropertiesTest {

    private OneConnectProperties oneConnectProperties;

    @BeforeEach
    public void setUp() {
        oneConnectProperties = new OneConnectProperties();
    }

    @Test
    public void testGetMessageType_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnectProperties.getMessageType());
    }

    @Test
    public void testSetMessageType_ShouldSetValueCorrectly() {
        String messageType = "testMessageType";
        oneConnectProperties.setMessageType(messageType);
        assertEquals(messageType, oneConnectProperties.getMessageType());
    }

    @Test
    public void testGetDelete_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnectProperties.getDelete());
    }

    @Test
    public void testSetDelete_ShouldSetValueCorrectly() {
        String delete = "testDelete";
        oneConnectProperties.setDelete(delete);
        assertEquals(delete, oneConnectProperties.getDelete());
    }

    @Test
    public void testGetChange_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnectProperties.getChange());
    }

    @Test
    public void testSetChange_ShouldSetValueCorrectly() {
        String change = "testChange";
        oneConnectProperties.setChange(change);
        assertEquals(change, oneConnectProperties.getChange());
    }

    @Test
    public void testSetMessageType_ShouldAllowNull() {
        oneConnectProperties.setMessageType("testMessageType");
        assertEquals("testMessageType", oneConnectProperties.getMessageType());

        oneConnectProperties.setMessageType(null);
        assertNull(oneConnectProperties.getMessageType());
    }

    @Test
    public void testSetDelete_ShouldAllowNull() {
        oneConnectProperties.setDelete("testDelete");
        assertEquals("testDelete", oneConnectProperties.getDelete());

        oneConnectProperties.setDelete(null);
        assertNull(oneConnectProperties.getDelete());
    }

    @Test
    public void testSetChange_ShouldAllowNull() {
        oneConnectProperties.setChange("testChange");
        assertEquals("testChange", oneConnectProperties.getChange());

        oneConnectProperties.setChange(null);
        assertNull(oneConnectProperties.getChange());
    }
}
