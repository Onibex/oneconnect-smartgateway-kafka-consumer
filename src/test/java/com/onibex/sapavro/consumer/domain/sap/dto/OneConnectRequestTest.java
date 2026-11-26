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

public class OneConnectRequestTest {

    private OneConnectRequest oneConnectRequest;
    private OneConnect oneConnect;

    @BeforeEach
    public void setUp() {
        oneConnectRequest = new OneConnectRequest();
        oneConnect = new OneConnect(); // Asegúrate de que esta clase esté definida.
    }

    @Test
    public void testGetOneconnect_WhenNotSet_ShouldReturnNull() {
        assertNull(oneConnectRequest.getOneconnect());
    }

    @Test
    public void testSetOneconnect_ShouldSetValueCorrectly() {
        oneConnectRequest.setOneconnect(oneConnect);
        assertEquals(oneConnect, oneConnectRequest.getOneconnect());
    }

    @Test
    public void testSetOneconnect_ShouldAllowNull() {
        oneConnectRequest.setOneconnect(oneConnect);
        assertEquals(oneConnect, oneConnectRequest.getOneconnect());

        oneConnectRequest.setOneconnect(null);
        assertNull(oneConnectRequest.getOneconnect());
    }
}
