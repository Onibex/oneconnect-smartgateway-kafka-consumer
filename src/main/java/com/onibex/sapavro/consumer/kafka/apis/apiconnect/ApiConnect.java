/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.apis.apiconnect;

import com.onibex.sapavro.consumer.kafka.apis.apiconnect.dto.CreateSinkConnectorRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(value = "ApiConnect", url = "${kafkaproperties.connecturl}")
public interface ApiConnect {
    @RequestMapping(method = RequestMethod.POST, value = "/connectors/", produces = "application/json")
    void createSinkConnector(@RequestBody CreateSinkConnectorRequest request);
}