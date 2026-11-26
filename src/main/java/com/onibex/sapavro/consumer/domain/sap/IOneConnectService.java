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
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnect;
import com.onibex.sapavro.consumer.domain.sap.dto.OneConnectRequest;

public interface IOneConnectService {
    void processOneConnectRequest(String rawOneConnectRequest);
    void processOneConnect(OneConnectRequest oneConnectRequest);
    String topicNameProvider(OneConnectRequest oneConnectRequest);
    void processDataError(String data, Exception ex);
}
