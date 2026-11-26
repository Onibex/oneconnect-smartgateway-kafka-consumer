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

import java.util.ArrayList;
import java.util.List;

public class OneConnectTest {

    private OneConnect oneConnect;
    private OneConnectProperties properties;
    private OneConnectBody body;
    private List<Metadata> metadata;

    @BeforeEach
    public void setUp() {
        oneConnect = new OneConnect();
        properties = new OneConnectProperties();
        body = new OneConnectBody();
        metadata = new ArrayList<>();
    }

    @Test
    public void testGetProperties_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnect.getProperties());
    }

    @Test
    public void testSetProperties_ShouldSetValueCorrectly() {
        oneConnect.setProperties(properties);
        assertEquals(properties, oneConnect.getProperties());
    }

    @Test
    public void testGetBody_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnect.getBody());
    }

    @Test
    public void testSetBody_ShouldSetValueCorrectly() {
        oneConnect.setBody(body);
        assertEquals(body, oneConnect.getBody());
    }

    @Test
    public void testGetMetadata_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnect.getMetadata());
    }

    @Test
    public void testSetMetadata_ShouldSetValueCorrectly() {
        oneConnect.setMetadata(metadata);
        assertEquals(metadata, oneConnect.getMetadata());
    }

    @Test
    public void testSetMetadata_WithEmptyList_ShouldSetEmptyList() {
        oneConnect.setMetadata(new ArrayList<>());
        assertEquals(0, oneConnect.getMetadata().size());
    }

    @Test
    public void testSetMetadata_WithNonEmptyList_ShouldSetListCorrectly() {
        Metadata meta = new Metadata(); // Asegúrate de que la clase Metadata esté definida
        metadata.add(meta);
        oneConnect.setMetadata(metadata);
        assertEquals(1, oneConnect.getMetadata().size());
        assertEquals(meta, oneConnect.getMetadata().get(0));
    }
}
