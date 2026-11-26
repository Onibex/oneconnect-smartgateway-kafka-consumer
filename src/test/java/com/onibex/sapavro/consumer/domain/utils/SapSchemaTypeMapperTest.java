/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.utils;

import com.onibex.sapavro.consumer.domain.utils.SapSchemaTypeMapper;
import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//TODO MODIFICAR PARA CUMPLIR CON EL NUEVO FORMATO DE LA CLASE
/**
public class SapSchemaTypeMapperTest {

    private final SapSchemaTypeMapper sapSchemaTypeMapper = new SapSchemaTypeMapper();

    @Test
    public void testTypeMapper_DoubleType() {
        SchemaBuilder.FieldAssembler<Schema> fieldAssembler = SchemaBuilder.record("TestRecord").fields();
        String key = "testKey";
        String expectedTypeClass = Double.class.getName();

        String result = sapSchemaTypeMapper.typeMapper("P", key, fieldAssembler);
        Schema schema = fieldAssembler.endRecord();

        assertEquals(expectedTypeClass, result);
        assertEquals(Schema.Type.RECORD, schema.getType());

        // Verifica que el campo sea de tipo UNION que incluye DOUBLE y NULL
        assertEquals(Schema.Type.UNION, schema.getField(key).schema().getType());
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.DOUBLE)));
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.NULL)));
    }

    @Test
    public void testTypeMapper_LongType() {
        SchemaBuilder.FieldAssembler<Schema> fieldAssembler = SchemaBuilder.record("TestRecord").fields();
        String key = "testKey";
        String expectedTypeClass = Long.class.getName();

        String result = sapSchemaTypeMapper.typeMapper("N", key, fieldAssembler);
        Schema schema = fieldAssembler.endRecord();

        assertEquals(expectedTypeClass, result);
        assertEquals(Schema.Type.RECORD, schema.getType());

        // Verifica que el campo sea de tipo UNION que incluye LONG y NULL
        assertEquals(Schema.Type.UNION, schema.getField(key).schema().getType());
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.LONG)));
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.NULL)));
    }

    @Test
    public void testTypeMapper_StringType() {
        SchemaBuilder.FieldAssembler<Schema> fieldAssembler = SchemaBuilder.record("TestRecord").fields();
        String key = "testKey";
        String expectedTypeClass = String.class.getName();

        String result = sapSchemaTypeMapper.typeMapper("C", key, fieldAssembler);
        Schema schema = fieldAssembler.endRecord();

        assertEquals(expectedTypeClass, result);
        assertEquals(Schema.Type.RECORD, schema.getType());

        // Verifica que el campo sea de tipo UNION que incluye STRING y NULL
        assertEquals(Schema.Type.UNION, schema.getField(key).schema().getType());
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.STRING)));
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.NULL)));
    }

    @Test
    public void testTypeMapper_TableType() {
        SchemaBuilder.FieldAssembler<Schema> fieldAssembler = SchemaBuilder.record("TestRecord").fields();
        String key = "testKey";
        Schema tableSchema = SchemaBuilder.record("TableRecord").fields()
                .requiredString("tableField")
                .endRecord();
        String expectedTypeClass = "table";

        String result = sapSchemaTypeMapper.typeMapper("table", key, fieldAssembler, tableSchema);
        Schema schema = fieldAssembler.endRecord();

        assertEquals(expectedTypeClass, result);
        assertEquals(Schema.Type.RECORD, schema.getType());

        // Verifica que el campo sea de tipo UNION que incluye ARRAY y NULL
        assertEquals(Schema.Type.UNION, schema.getField(key).schema().getType());
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.createArray(tableSchema)));
        assertTrue(schema.getField(key).schema().getTypes().contains(Schema.create(Schema.Type.NULL)));
    }
}
*/