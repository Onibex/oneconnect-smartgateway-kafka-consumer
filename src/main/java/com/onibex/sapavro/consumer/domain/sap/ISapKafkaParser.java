/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap;

import com.fasterxml.jackson.databind.JsonMappingException;

import com.google.gson.JsonObject;
import com.onibex.sapavro.consumer.domain.sap.dto.*;
import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;
import org.apache.avro.generic.GenericRecord;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public interface ISapKafkaParser {
    List<KafkaKeyValuePair> getRecordList(OneConnectBody oneConnectBody, List<Metadata> listMetadata, String delete);
    Metadata metadataLocator(List<Metadata> metadata, String tableName);
}
