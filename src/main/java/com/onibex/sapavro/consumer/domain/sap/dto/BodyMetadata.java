/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

public class BodyMetadata {

    private String fieldname;
    private String offset;
    private String length;
    private String type;
    private String fieldtext;
    private String keyflag;
    private String decimals;

    public String getFieldname() {
        return fieldname;
    }

    public void setFieldname(String fieldname) {
        this.fieldname = fieldname;
    }

    public String getOffset() {
        return offset;
    }

    public void setOffset(String offset) {
        this.offset = offset;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFieldtext() {
        return fieldtext;
    }

    public void setFieldtext(String fieldtext) {
        this.fieldtext = fieldtext;
    }

    public String getKeyflag() {
        return keyflag;
    }

    public void setKeyflag(String keyflag) {
        this.keyflag = keyflag;
    }

    public String getDecimals() {
        return decimals;
    }

    public void setDecimals(String decimals) {
        this.decimals = decimals;
    }

    /**
     * Special characters should be cleaned from Saptable because avro has ilegal characters that sometimes are send
     * from sap like "/"
     */
    public void cleanFieldName() {
        setFieldname(getFieldname().replaceAll("/", "_"));
    }


}
