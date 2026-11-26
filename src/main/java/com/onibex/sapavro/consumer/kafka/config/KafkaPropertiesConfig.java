/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.kafka.config;

import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "kafkaproperties")
@Configuration("kafkaproperties-conf")
public class KafkaPropertiesConfig {

    private String bootstrapaddress;

    private Integer topicpartitions;

    private Short topicreplicas;

    private String topicmessagesize;

    private String groupid;

    private String schemaregistryurl;

    private String connecturl;

    private String dbuser;

    private String dbpassword;

    private String connecttargetdatabaseurl;

    private String connectorclass;

    private String retentiontime;

    private String connectorinsertmode;

    private String securityprotocol;

    private String saslmechanism;

    private String clientdnslookup;

    private String schemauser;

    private String schemapassword;

    private String sasluser;

    private String saslpassword;

    private String clientid;

    private String deploymenttype;

    private String transform;

    private String extracttimestamp;
    private String timestampfield;
    private String dialect;

    private String cleanuppolicy;

    private String compression;

    public String getTransform() {
        return transform;
    }

    public void setTransform(String transform) {
        this.transform = transform;
    }

    public String getExtracttimestamp() {
        return extracttimestamp;
    }

    public void setExtracttimestamp(String extracttimestamp) {
        this.extracttimestamp = extracttimestamp;
    }

    public String getTimestampfield() {
        return timestampfield;
    }

    public void setTimestampfield(String timestampfield) {
        this.timestampfield = timestampfield;
    }

    public String getDialect() {
        return dialect;
    }

    public void setDialect(String dialect) {
        this.dialect = dialect;
    }

    public String getBootstrapaddress() {
        return bootstrapaddress;
    }

    public void setBootstrapaddress(String bootstrapaddress) {
        this.bootstrapaddress = bootstrapaddress;
    }

    public Integer getTopicpartitions() {
        return topicpartitions;
    }

    public void setTopicpartitions(Integer topicpartitions) {
        this.topicpartitions = topicpartitions;
    }

    public Short getTopicreplicas() {
        return topicreplicas;
    }

    public void setTopicreplicas(Short topicreplicas) {
        this.topicreplicas = topicreplicas;
    }

    public String getTopicmessagesize() {
        return topicmessagesize;
    }

    public void setTopicmessagesize(String topicmessagesize) {
        this.topicmessagesize = topicmessagesize;
    }

    public String getGroupid() {
        return groupid;
    }

    public void setGroupid(String groupid) {
        this.groupid = groupid;
    }

    public String getSchemaregistryurl() {
        return schemaregistryurl;
    }

    public void setSchemaregistryurl(String schemaregistryurl) {
        this.schemaregistryurl = schemaregistryurl;
    }

    public String getConnecturl() {
        return connecturl;
    }

    public void setConnecturl(String connecturl) {
        this.connecturl = connecturl;
    }

    public String getDbuser() {
        return dbuser;
    }

    public void setDbuser(String dbuser) {
        this.dbuser = dbuser;
    }

    public String getDbpassword() {
        return dbpassword;
    }

    public void setDbpassword(String dbpassword) {
        this.dbpassword = dbpassword;
    }

    public String getConnecttargetdatabaseurl() {
        return connecttargetdatabaseurl;
    }

    public void setConnecttargetdatabaseurl(String connecttargetdatabaseurl) {
        this.connecttargetdatabaseurl = connecttargetdatabaseurl;
    }

    public String getConnectorclass() {
        return connectorclass;
    }

    public void setConnectorclass(String connectorclass) {
        this.connectorclass = connectorclass;
    }

    public String getRetentiontime() {
        return retentiontime;
    }

    public void setRetentiontime(String retentiontime) {
        this.retentiontime = retentiontime;
    }

    public String getConnectorinsertmode() {
        return connectorinsertmode;
    }

    public void setConnectorinsertmode(String connectorinsertmode) {
        this.connectorinsertmode = connectorinsertmode;
    }

    public String getSecurityprotocol() {
        return securityprotocol;
    }

    public void setSecurityprotocol(String securityprotocol) {
        this.securityprotocol = securityprotocol;
    }

    public String getSaslmechanism() {
        return saslmechanism;
    }

    public void setSaslmechanism(String saslmechanism) {
        this.saslmechanism = saslmechanism;
    }

    public String getClientdnslookup() {
        return clientdnslookup;
    }

    public void setClientdnslookup(String clientdnslookup) {
        this.clientdnslookup = clientdnslookup;
    }

    public String getSchemauser() {
        return schemauser;
    }

    public void setSchemauser(String schemauser) {
        this.schemauser = schemauser;
    }

    public String getSchemapassword() {
        return schemapassword;
    }

    public void setSchemapassword(String schemapassword) {
        this.schemapassword = schemapassword;
    }

    public String getSasluser() {
        return sasluser;
    }

    public void setSasluser(String sasluser) {
        this.sasluser = sasluser;
    }

    public String getSaslpassword() {
        return saslpassword;
    }

    public void setSaslpassword(String saslpassword) {
        this.saslpassword = saslpassword;
    }

    public String getClientid() {return clientid; }

    public void setClientid(String clientid) {this.clientid = clientid; }

    public String getDeploymenttype() {
        return deploymenttype;
    }

    public void setDeploymenttype(String deploymenttype) {
        this.deploymenttype = deploymenttype;
    }

    public String getCleanuppolicy() {
        return cleanuppolicy;
    }

    public void setCleanuppolicy(String cleanuppolicy) {
        this.cleanuppolicy = cleanuppolicy;
    }

    public String getCompression() {
        return compression;
    }

    public void setCompression(String compression) {
        this.compression = compression;
    }
}
