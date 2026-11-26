/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

import org.apache.avro.generic.GenericRecord;

public class KafkaKeyValuePair {
    GenericRecord key;
    GenericRecord value;

    public GenericRecord getKey() {
        return key;
    }

    public void setKey(GenericRecord key) {
        this.key = key;
    }

    public GenericRecord getValue() {
        return value;
    }

    public void setValue(GenericRecord value) {
        this.value = value;
    }

    public KafkaKeyValuePair(GenericRecord key, GenericRecord value) {
        this.key = key;
        this.value = value;
    }
}
