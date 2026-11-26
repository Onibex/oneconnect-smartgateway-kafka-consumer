/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.utils;

import com.google.gson.Gson;
import com.onibex.sapavro.consumer.domain.sap.dto.BodyMetadata;
import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class SapSchemaTypeMapper {

    public void typeMapper(BodyMetadata bodyMetadata, SchemaBuilder.FieldAssembler schemabuilder) {
        boolean isKey = "X".equals(bodyMetadata.getKeyflag());
        String doc = generateFieldDoc(bodyMetadata);
        if (isKey) {
            buildKeySchemaField(bodyMetadata.getType(), bodyMetadata.getFieldname(), schemabuilder, doc);
        } else {
            buildNonKeySchemaField(bodyMetadata.getType(), bodyMetadata.getFieldname(), schemabuilder, null, doc);
        }
    }

    public void typeMapper(BodyMetadata bodyMetadata, SchemaBuilder.FieldAssembler schemabuilder, Schema tableSchema) {
        boolean isKey = "X".equals(bodyMetadata.getKeyflag());
        String doc = generateFieldDoc(bodyMetadata);
        if (isKey) {
            buildKeySchemaField(bodyMetadata.getType(), bodyMetadata.getFieldname(), schemabuilder, doc);
        } else {
            buildNonKeySchemaField(bodyMetadata.getType(), bodyMetadata.getFieldname(), schemabuilder, tableSchema, doc);
        }
    }

    /**
     * Builds schema field for key fields (with noDefault)
     */
    private void buildKeySchemaField(String type, String key, SchemaBuilder.FieldAssembler<Schema> schemabuilder, String doc) {
        switch (type) {
            case "C":
                schemabuilder.name(key).doc(doc).type().stringType().noDefault();
                break;
            case "D":
                schemabuilder.name(key).doc(doc).type().stringType().noDefault();
                break;
            case "T":
                schemabuilder.name(key).doc(doc).type().stringType().noDefault();
                break;
            case "P":
                schemabuilder.name(key).doc(doc).type().doubleType().noDefault();
                break;
            case "N":
                schemabuilder.name(key).doc(doc).type().longType().noDefault();
                break;
            case "s":
            case "I":
                schemabuilder.name(key).doc(doc).type().intType().noDefault();
                break;
            case "X":
                schemabuilder.name(key).doc(doc).type().bytesType().noDefault();
                break;
            default:
                schemabuilder.name(key).doc(doc).type().stringType().noDefault();
                break;
        }
    }

    /**
     * Builds schema field for non-key fields (with optional)
     */
    private void buildNonKeySchemaField(String type, String key, SchemaBuilder.FieldAssembler<Schema> schemabuilder, Schema tableSchema, String doc) {
        switch (type) {
            case "C":
                schemabuilder.name(key).doc(doc).type().optional().stringType();
                break;
            case "D":
                schemabuilder.name(key).doc(doc).type().optional().stringType();
                break;
            case "T":
                schemabuilder.name(key).doc(doc).type().optional().stringType();
                break;
            case "P":
                schemabuilder.name(key).doc(doc).type().optional().doubleType();
                break;
            case "N":
                schemabuilder.name(key).doc(doc).type().optional().longType();
                break;
            case "s":
            case "I":
                schemabuilder.name(key).doc(doc).type().optional().intType();
                break;
            case "table":
                if (tableSchema != null) {
                    schemabuilder.name(key).type().optional().array().items(tableSchema);
                } else {
                    schemabuilder.name(key).doc(doc).type().optional().stringType();
                }
                break;
            case "X":
                schemabuilder.name(key).doc(doc).type().optional().bytesType();
                break;
            default:
                schemabuilder.name(key).doc(doc).type().optional().stringType();
                break;
        }
    }

    public String typeIdentifier(String type) {
        String typeClass = "";
        switch (type) {
            case "C":
            case "D":
            case "T":
                typeClass = String.class.getName();
                break;
            case "P":
                typeClass = Double.class.getName();
                break;
            case "N":
                typeClass = Long.class.getName();
                break;
            case "s":
            case "I":
                typeClass = Integer.class.getName();
                break;
            case "X":
                typeClass = java.nio.ByteBuffer.class.getName();
                break;
            case "table":
                typeClass = "table";
                break;
            default:
                typeClass = String.class.getName();
                break;
        }
        return typeClass;
    }

    private String generateFieldDoc(BodyMetadata bodyMetadata) {
        Map<String, Object> docMap = new HashMap<>();
        docMap.put("fieldtext", safeString(bodyMetadata.getFieldtext()));
        docMap.put("length", safeString(bodyMetadata.getLength()));
        docMap.put("decimals", safeString(bodyMetadata.getDecimals()));

        return new Gson().toJson(docMap);
    }

    private String safeString(String value) {
        return value != null ? value : "";
    }


}