/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "sapproperties")
@Configuration("sapproperties-conf")
public class SapServicePropertiesConfig {

    private String client;

    private String environment;

    private String regexsource;

    private String useprefix;

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getRegexsource() {
        return regexsource;
    }

    public void setRegexsource(String regexsource) {
        this.regexsource = regexsource;
    }

    public String getUseprefix() {
        return useprefix;
    }

    public void setUseprefix(String useprefix) {
        this.useprefix = useprefix;
    }
}
