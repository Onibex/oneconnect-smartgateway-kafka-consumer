/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SapTypeConverterTest {

    private final SapTypeConverter sapTypeConverter = new SapTypeConverter();

    @Test
    public void testSapTypeConverter_Long() {
        Object result = sapTypeConverter.sapTypeConverter("long", 100L);
        assertEquals(100L, result);
    }

    @Test
    public void testSapTypeConverter_Double() {
        Object result = sapTypeConverter.sapTypeConverter("double", 100.5);
        assertEquals(100.5, result);
    }

    @Test
    public void testSapTypeConverter_Integer() {
        Object result = sapTypeConverter.sapTypeConverter("int", 100);
        assertEquals(100, result);
    }

    @Test
    public void testSapTypeConverter_String() {
        Object result = sapTypeConverter.sapTypeConverter("string", "Hello");
        assertEquals("Hello", result);
    }

    @Test
    public void testSapTypeConverter_Float() {
        Object result = sapTypeConverter.sapTypeConverter("float", 100.5f);
        assertEquals(100.5f, result);
    }

    @Test
    public void testSapTypeConverter_Default() {
        Object result = sapTypeConverter.sapTypeConverter("object", "Hello");
        assertEquals("Hello", result);
    }

    @Test
    public void testSapLongConverter_Long() {
        Object result = sapTypeConverter.sapLongConverter(100L);
        assertEquals(100L, result);
    }

    @Test
    public void testSapLongConverter_Double() {
        Object result = sapTypeConverter.sapLongConverter(100.5);
        assertEquals(100L, result);
    }

    @Test
    public void testSapLongConverter_Float() {
        Object result = sapTypeConverter.sapLongConverter(100.5f);
        assertEquals(100L, result);
    }

    @Test
    public void testSapLongConverter_Integer() {
        Object result = sapTypeConverter.sapLongConverter(100);
        assertEquals(100L, result);
    }

    @Test
    public void testSapLongConverter_String() {
        Object result = sapTypeConverter.sapLongConverter("100");
        assertEquals(100L, result);
    }

    @Test
    public void testSapFloatConverter_Float() {
        Object result = sapTypeConverter.sapFloatConverter(100.5f);
        assertEquals(100.5f, result);
    }

    @Test
    public void testSapFloatConverter_Long() {
        Object result = sapTypeConverter.sapFloatConverter(100L);
        assertEquals(100F, result);
    }

    @Test
    public void testSapFloatConverter_Double() {
        Object result = sapTypeConverter.sapFloatConverter(100.5);
        assertEquals(100.5f, result);
    }

    @Test
    public void testSapFloatConverter_Integer() {
        Object result = sapTypeConverter.sapFloatConverter(100);
        assertEquals(100.0F, result);
    }

    @Test
    public void testSapFloatConverter_String() {
        Object result = sapTypeConverter.sapFloatConverter("100");
        assertEquals(100.0f, result);
    }

    @Test
    public void testSapIntegerConverter_Integer() {
        Object result = sapTypeConverter.sapIntegerConverter(100);
        assertEquals(100, result);
    }

    @Test
    public void testSapIntegerConverter_Long() {
        Object result = sapTypeConverter.sapIntegerConverter(100L);
        assertEquals(100, result);
    }

    @Test
    public void testSapIntegerConverter_Double() {
        Object result = sapTypeConverter.sapIntegerConverter(100.5);
        assertEquals(100, result);
    }

    @Test
    public void testSapIntegerConverter_Float() {
        Object result = sapTypeConverter.sapIntegerConverter(100.5f);
        assertEquals(100, result);
    }

    @Test
    public void testSapIntegerConverter_String() {
        Object result = sapTypeConverter.sapIntegerConverter("100");
        assertEquals(100, result);
    }

    @Test
    public void testSapDoubleConverter_Long() {
        Object result = sapTypeConverter.sapDoubleConverter(100L);
        assertEquals(100.0, result);
    }

    @Test
    public void testSapDoubleConverter_Double() {
        Object result = sapTypeConverter.sapDoubleConverter(100.5);
        assertEquals(100.5, result);
    }

    @Test
    public void testSapDoubleConverter_Float() {
        Object result = sapTypeConverter.sapDoubleConverter(100.5f);
        assertEquals(100.5, result);
    }

    @Test
    public void testSapDoubleConverter_Integer() {
        Object result = sapTypeConverter.sapDoubleConverter(100);
        assertEquals(100.0, result);
    }

    @Test
    public void testSapDoubleConverter_String() {
        Object result = sapTypeConverter.sapDoubleConverter("100.5");
        assertEquals(100.5, result);
    }

    @Test
    public void testSapStringConverter_Long() {
        Object result = sapTypeConverter.sapStringConverter(100L);
        assertEquals("100", result);
    }

    @Test
    public void testSapStringConverter_Double() {
        Object result = sapTypeConverter.sapStringConverter(100.5);
        assertEquals("100.5", result);
    }

    @Test
    public void testSapStringConverter_Integer() {
        Object result = sapTypeConverter.sapStringConverter(100);
        assertEquals("100", result);
    }

    @Test
    public void testSapStringConverter_Float() {
        Object result = sapTypeConverter.sapStringConverter(100.5f);
        assertEquals("100.5", result);
    }

    @Test
    public void testSapStringConverter_Boolean() {
        Object result = sapTypeConverter.sapStringConverter(true);
        assertEquals("true", result);
    }

    @Test
    public void testSapStringConverter_Byte() {
        Object result = sapTypeConverter.sapStringConverter((byte) 65);
        assertEquals("65", result);
    }

    @Test
    public void testSapStringConverter_String() {
        Object result = sapTypeConverter.sapStringConverter("Hello");
        assertEquals("Hello", result);
    }

}
