/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericRecord;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KafkaKeyValuePairTest {

    @Test
    public void testGetKey() {
        // Define the Avro schema for the key
        Schema keySchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"KeyRecord\",\"fields\":[{\"name\":\"field1\",\"type\":\"string\"}]}");

        // Create a sample key
        GenericRecord key = new GenericData.Record(keySchema);
        key.put("field1", "value1");

        // Define the Avro schema for the value
        Schema valueSchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"ValueRecord\",\"fields\":[{\"name\":\"field2\",\"type\":\"int\"}]}");

        // Create a sample value
        GenericRecord value = new GenericData.Record(valueSchema);
        value.put("field2", 123);

        // Create a KafkaKeyValuePair instance
        KafkaKeyValuePair pair = new KafkaKeyValuePair(key, value);

        // Verify that the getKey() method returns the correct key
        Assertions.assertEquals(key, pair.getKey());
    }

    @Test
    public void testGetValue() {
        // Define the Avro schema for the key
        Schema keySchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"KeyRecord\",\"fields\":[{\"name\":\"field1\",\"type\":\"string\"}]}");

        // Create a sample key
        GenericRecord key = new GenericData.Record(keySchema);
        key.put("field1", "value1");

        // Define the Avro schema for the value
        Schema valueSchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"ValueRecord\",\"fields\":[{\"name\":\"field2\",\"type\":\"int\"}]}");

        // Create a sample value
        GenericRecord value = new GenericData.Record(valueSchema);
        value.put("field2", 123);

        // Create a KafkaKeyValuePair instance
        KafkaKeyValuePair pair = new KafkaKeyValuePair(key, value);

        // Verify that the getValue() method returns the correct value
        Assertions.assertEquals(value, pair.getValue());
    }

    @Test
    public void testSetKey() {
        // Define the Avro schema for the key
        Schema keySchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"KeyRecord\",\"fields\":[{\"name\":\"field1\",\"type\":\"string\"}]}");

        // Create a sample key
        GenericRecord key = new GenericData.Record(keySchema);
        key.put("field1", "value1");

        // Define the Avro schema for the value
        Schema valueSchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"ValueRecord\",\"fields\":[{\"name\":\"field2\",\"type\":\"int\"}]}");

        // Create a sample value
        GenericRecord value = new GenericData.Record(valueSchema);
        value.put("field2", 123);

        // Create a KafkaKeyValuePair instance
        KafkaKeyValuePair pair = new KafkaKeyValuePair(key, value);

        // Define the Avro schema for the new key
        Schema newKeySchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"NewKeyRecord\",\"fields\":[{\"name\":\"newField\",\"type\":\"string\"}]}");

        // Create a new key
        GenericRecord newKey = new GenericData.Record(newKeySchema);
        newKey.put("newField", "newValue");

        // Set the new key
        pair.setKey(newKey);

        // Verify that the setKey() method sets the key correctly
        Assertions.assertEquals(newKey, pair.getKey());
    }

    @Test
    public void testSetValue() {
        // Define the Avro schema for the key
        Schema keySchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"KeyRecord\",\"fields\":[{\"name\":\"field1\",\"type\":\"string\"}]}");

        // Create a sample key
        GenericRecord key = new GenericData.Record(keySchema);
        key.put("field1", "value1");

        // Define the Avro schema for the value
        Schema valueSchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"ValueRecord\",\"fields\":[{\"name\":\"field2\",\"type\":\"int\"}]}");

        // Create a sample value
        GenericRecord value = new GenericData.Record(valueSchema);
        value.put("field2", 123);

        // Create a KafkaKeyValuePair instance
        KafkaKeyValuePair pair = new KafkaKeyValuePair(key, value);

        // Define the Avro schema for the new value
        Schema newValueSchema = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"NewValueRecord\",\"fields\":[{\"name\":\"newField\",\"type\":\"string\"}]}");

        // Create a new value
        GenericRecord newValue = new GenericData.Record(newValueSchema);
        newValue.put("newField", "newValue");

        // Set the new value
        pair.setValue(newValue);

        // Verify that the setValue() method sets the value correctly
        Assertions.assertEquals(newValue, pair.getValue());
    }
}
