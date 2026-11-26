/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.impl;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.onibex.sapavro.consumer.domain.sap.ISapKafkaParser;
import com.onibex.sapavro.consumer.domain.sap.dto.*;
import com.onibex.sapavro.consumer.domain.utils.OneConnectProcessor;
import com.onibex.sapavro.consumer.domain.utils.SapSchemaTypeMapper;
import com.onibex.sapavro.consumer.domain.utils.SapTypeConverter;
import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.generic.GenericRecordBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SapKafkaParser implements ISapKafkaParser {

    private final SapSchemaTypeMapper sapSchemaTypeMapper;
    private final SapTypeConverter sapTypeConverter;
    private final OneConnectProcessor oneConnectProcessor;

    @Autowired
    SapKafkaParser(SapSchemaTypeMapper sapTypeMapper, SapTypeConverter sapTypeConverter, OneConnectProcessor oneConnectProcessor) {
        this.sapSchemaTypeMapper = sapTypeMapper;
        this.sapTypeConverter = sapTypeConverter;
        this.oneConnectProcessor = oneConnectProcessor;
    }

    /**
     * Generates a list of Kafka key-value pairs from OneConnectBody data.
     * If the delete flag is set, it creates tombstone records.
     *
     * @param oneConnectBody   The body containing the data.
     * @param listMetadata     The metadata list used for filtering and processing.
     * @param delete           The delete flag ("X" for tombstone records).
     * @return                 A list of KafkaKeyValuePair objects.
     */
    public List<KafkaKeyValuePair> getRecordList(OneConnectBody oneConnectBody, List<Metadata> listMetadata, String delete) {
        List<KafkaKeyValuePair> records = new ArrayList<>();
        //Get only the metadata of the parent table
        Metadata metadata = metadataLocator(listMetadata, oneConnectBody.getTable());
        Schema schemaKey=getKeySchema(oneConnectBody, listMetadata);
        Schema schemaValue=getValueSchema(oneConnectBody, listMetadata);
        oneConnectBody.getData().forEach(entry -> {
            oneConnectBody.cleanData();
            GenericRecord key = keyAssembler(metadata.keyFieldFilter(entry), oneConnectBody, listMetadata,schemaKey);
            GenericRecord value;
            // Check the SAP flag for delete to create tombstone records
            if (delete.equalsIgnoreCase("X")) {
                value = null;
            } else {
                value = valueAssembler(entry, oneConnectBody, listMetadata, schemaValue);
            }
            KafkaKeyValuePair pair = new KafkaKeyValuePair(key, value);
            records.add(pair);
        });
        return records;
    }

    /**
     * Assembles a value record for Kafka from JSON entry and metadata.
     *
     * @param entry        JSON entry data.
     * @param oneConnectBody   The body containing additional data.
     * @param listMetadata Metadata list used to assist the assembly.
     * @return             A GenericRecord representing the value.
     */
    private GenericRecord valueAssembler(JsonObject entry, OneConnectBody oneConnectBody, List<Metadata> listMetadata, Schema schema) {
        Metadata tableMetadata = metadataLocator(listMetadata, oneConnectBody.getTable());
        /**
        Schema schema = schemaValueBuilder(oneConnectBody.getTable(), schemaBuilderValueProvider(oneConnectBody.getTable()), listMetadata);
        //Add Custom properties to the main schema
        addSchemaProperties(schema,tableMetadata);
         */
        LinkedHashMap<String, Object> hashMap = sapDataRectifier(new Gson().fromJson(entry, LinkedHashMap.class), tableMetadata);
        this.oneConnectProcessor.processMap(hashMap, listMetadata);
        return genericRecordBuilder(schema, hashMap);
    }

    /**
     * Assembles a key record for Kafka from JSON entry and metadata.
     *
     * @param entry        JSON entry data.
     * @param oneConnectBody   The body containing additional data.
     * @param listMetadata     Metadata used to locate and assemble the key.
     * @return             A GenericRecord representing the key.
     */
    private GenericRecord keyAssembler(JsonObject entry, OneConnectBody oneConnectBody, List<Metadata> listMetadata, Schema schema) {
        Metadata metadata = metadataLocator(listMetadata, oneConnectBody.getTable());
        LinkedHashMap<String, Object> hashMap = sapDataRectifier(new Gson().fromJson(entry, LinkedHashMap.class), metadata);
         return genericRecordBuilder(schema, hashMap);
    }

    private Schema getValueSchema(OneConnectBody oneConnectBody, List<Metadata> listMetadata){
        Metadata tableMetadata = metadataLocator(listMetadata, oneConnectBody.getTable());
        Schema schema = schemaValueBuilder(oneConnectBody.getTable(), schemaBuilderValueProvider(oneConnectBody.getTable()), listMetadata);
        //Add Custom properties to the main schema
        addSchemaProperties(schema,tableMetadata);
        return schema;
    }

    private Schema getKeySchema(OneConnectBody oneConnectBody, List<Metadata> listMetadata){
        Metadata tableMetadata = metadataLocator(listMetadata, oneConnectBody.getTable());
        SchemaBuilder.FieldAssembler<Schema> builder = schemaBuilderKeyProvider(oneConnectBody.getTable());
        Schema schema = schemaKeyBuilder(builder, tableMetadata);
        addSchemaProperties(schema,tableMetadata);
        return schema;
    }

    //TODO este metodo se mantuvo porque puede ser util luego para agregar valores personalizados al schema
    /**
     * Add custon properties to the schema field that come from the sap metadata.
     *
     * @param schema        JSON entry data.
     * @param metadata   The body containing additional data.
     * @return             A GenericRecord representing the key.
     */
    private void addSchemaProperties(Schema schema, Metadata metadata){
    /**
        schema.getFields().forEach(field -> {
            metadata.getMetadata().forEach(bodyMetadata -> {
                if(bodyMetadata.getFieldname().equalsIgnoreCase(field.name()) && bodyMetadata.getType()!="table"){
                    field.addProp("fieldtext",bodyMetadata.getFieldtext());
                    field.addProp("length",bodyMetadata.getLength());
                }
            });
        });
     */
    }

    /**
     * Provides the schema builder for value records.
     *
     * @param tablename The name of the table used to build the schema.
     * @return          A schema builder for value records.
     */
    private SchemaBuilder.FieldAssembler schemaBuilderValueProvider(String tablename) {
        return SchemaBuilder.record("value").namespace("com.onibex." + tablename.toLowerCase()).fields();
    }

    /**
     * Provides the schema builder for key records.
     *
     * @param tablename The name of the table used to build the schema.
     * @return          A schema builder for key records.
     */
    private SchemaBuilder.FieldAssembler schemaBuilderKeyProvider(String tablename) {
        return SchemaBuilder.record("key").namespace("com.onibex." + tablename.toLowerCase()).fields();
    }

    /**
     * Constructs the schema for value records, handling nested tables and type conversion.
     * It recursively builds schemas for nested tables.
     *
     * @param schemaBuilder   The schema builder used to create the record structure.
     * @param listMetadata    Metadata list for finding field types.
     * @return                The Avro schema for the value.
     */
    private Schema schemaValueBuilder(String tableName, SchemaBuilder.FieldAssembler schemaBuilder, List<Metadata> listMetadata) {
        listMetadata.forEach(metadata -> {
            if(metadata.getTable().equalsIgnoreCase(tableName)){
                metadata.getMetadata().forEach(bodyMetadata -> {
                    if (bodyMetadata.getType().equalsIgnoreCase("table") ) {
                        // Recursively call to build the schema for nested tables
                        Schema tableSchema = schemaValueBuilder(bodyMetadata.getFieldname(), schemaBuilderValueProvider(bodyMetadata.getFieldname()), listMetadata);
                        // Add the schema here for array type handling since it's a table
                        sapSchemaTypeMapper.typeMapper(bodyMetadata, schemaBuilder, tableSchema);
                        //add custom properties from sap metadata to the nested schema
                        addSchemaProperties(tableSchema, metadata);
                    } else {
                        sapSchemaTypeMapper.typeMapper(bodyMetadata, schemaBuilder);
                    }
                });
            }
        });
        return (Schema) schemaBuilder.endRecord();
    }

    /**
     * Constructs the schema for key records, converting types as necessary.
     *
     * @param schemaBuilder The schema builder used to create the record structure.
     * @param metadata      Metadata used to find field types.
     * @return              The Avro schema for the key.
     */
    private Schema schemaKeyBuilder( SchemaBuilder.FieldAssembler schemaBuilder, Metadata metadata) {
        metadata.getMetadata().forEach(bodyMetadata -> {
            if(bodyMetadata.getKeyflag().equalsIgnoreCase("X")){
                sapSchemaTypeMapper.typeMapper(bodyMetadata, schemaBuilder);
            }
        });
        return (Schema) schemaBuilder.endRecord();
    }

    private GenericRecord genericRecordBuilder(Schema schema, Map<String, Object> map) {
        GenericRecordBuilder recordBuilder = new GenericRecordBuilder(schema);

        schema.getFields().forEach(field -> {
            String fieldName = field.name();
            Object value = map.get(fieldName);
            Schema fieldSchema = field.schema();
            if (value instanceof Map) {
                // If the value is a map, assume it's a nested record
                Schema nestedSchema = getNonNullSchema(fieldSchema);
                value = genericRecordBuilder(nestedSchema, (Map<String, Object>) value);
            } else if (value instanceof List) {
                // If the value is a list, assume it's a list of records
                Schema arraySchema = getNonNullSchema(fieldSchema);
                Schema itemSchema = arraySchema.getElementType(); // Get the schema for list items
                value = ((List<Map<String, Object>>) value).stream()
                        .map(item -> genericRecordBuilder(itemSchema, item))
                        .collect(Collectors.toList());
            } else {
                Schema actualSchema = getNonNullSchema(fieldSchema);
                String type = actualSchema.getType().getName(); // Get the field type, e.g., "string"
                // Pass through converter first because the Avro schema type differs from the actual class type
                // Example: (e.g., "string" or "long") vs ("java.lang.String" or "java.lang.Long")
                value = sapTypeConverter.sapTypeConverter(type, value); // Pass to sapTypeConverter
            }

            recordBuilder.set(fieldName, value);
        });
        return recordBuilder.build();
    }

    /**
     * Extracts the non-null schema from a field schema.
     * Handles both optional fields (union with null) and required fields (direct type).
     *
     * @param fieldSchema the field schema to analyze
     * @return the actual data type schema (without null)
     */
    private Schema getNonNullSchema(Schema fieldSchema) {
        if (fieldSchema.isNullable()) {
            return fieldSchema.getTypes().get(1);
        } else {
            return fieldSchema;
        }
    }
    /**
     * Locates the metadata for a given table name.
     *
     * @param metadata   List of metadata objects.
     * @param tableName  Name of the table.
     * @return           The corresponding Metadata object.
     */
    public Metadata metadataLocator(List<Metadata> metadata, String tableName) {
        Optional<Metadata> filteredMetadata = metadata.stream().filter
                (m -> m.getTable().equalsIgnoreCase(tableName)).findFirst();
        //Clean metadata before use
        filteredMetadata.get().cleanMetadata();
        return filteredMetadata.get();
    }

    /**
     * Assembles a LinkedHashMap with the real types generate by SapTypeConverter class.
     *
     * @param hashMap        Original data.
     * @param metadata     Metadata used to locate and assemble the key.
     * @return             A LinkedHashMap with the types verified.
     */
    private LinkedHashMap<String, Object> sapDataRectifier(LinkedHashMap<String, Object> hashMap, Metadata metadata){
        LinkedHashMap<String, Object> data = new LinkedHashMap<>();
        hashMap.forEach((key, value) -> {
            String typeResult = sapSchemaTypeMapper.typeIdentifier(metadata.typeFinder(key));
            data.put(key, sapTypeConverter.sapTypeConverter(typeResult, value));
        });
        return data;
    }
}
