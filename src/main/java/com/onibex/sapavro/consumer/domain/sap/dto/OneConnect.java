/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */


package com.onibex.sapavro.consumer.domain.sap.dto;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class OneConnect {

    private OneConnectProperties properties;
    private OneConnectBody body;
    private List<Metadata> metadata;


    public OneConnectProperties getProperties() {
        return properties;
    }

    public void setProperties(OneConnectProperties properties) {
        this.properties = properties;
    }

    public OneConnectBody getBody() {
        return body;
    }

    public void setBody(OneConnectBody body) {
        this.body = body;
    }

    public List<Metadata> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<Metadata> metadata) {
        this.metadata = metadata;
    }

}