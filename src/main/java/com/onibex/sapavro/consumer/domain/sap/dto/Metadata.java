/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.sap.dto;

import com.google.gson.JsonObject;

import java.util.List;
import java.util.stream.Collectors;

public class Metadata {

    private String table;
    private List<BodyMetadata> metadata;

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    public List<BodyMetadata> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<BodyMetadata> metadata) {
        this.metadata = metadata;
    }

    /**
     * Special characters should be cleaned from Saptable because avro has ilegal characters that sometimes are send
     * from sap like "/"
     */
    public void cleanMetadata(){
        this.metadata.forEach(entry ->{
            entry.cleanFieldName();
        });
    }

    public String getKeyFieldNames(){
        String keyFieldNames = "";
        for(BodyMetadata metadata :this.metadata) {
            if (!metadata.getKeyflag().isEmpty()){
                /**
                 * BE CAREFUL HERE SAP SEND METADATA FIELDNAME IN UPPERCASE BUT IN DATA ARE REPRESENT IN LOWER CASE
                 */
                keyFieldNames=keyFieldNames+metadata.getFieldname().toLowerCase()+",";
            }
        }
        /**
         * Remove last (,) from keyFieldNames;
         */
        keyFieldNames = keyFieldNames.substring(0,keyFieldNames.length() - 1);
        return keyFieldNames;
    }

    /**
     *
     * @param fields data to be filtered
     *               NOTE:X is true F is false
     * @return
     */
    public JsonObject keyFieldFilter(JsonObject fields){
        JsonObject keyFields= new JsonObject();
        this.metadata.forEach(entry->{
            if (entry.getKeyflag().equalsIgnoreCase("X")){
                /**
                 * BE CAREFUL HERE SAP SEND METADATA FIELDNAME IN UPPERCASE BUT IN DATA ARE REPRESENT IN LOWER CASE
                 */
                keyFields.add(entry.getFieldname().toLowerCase(),fields.get(entry.getFieldname().toLowerCase()));
            }
        });
        return keyFields;
    }


    public String typeFinder(String dataName){
        List<BodyMetadata> metadataList = this.metadata.stream().filter(metadata->{
                    return metadata.getFieldname().equalsIgnoreCase(dataName);
                }
        ).collect(Collectors.toList());

        if(null == metadataList || metadataList.isEmpty()){
            throw new RuntimeException("Error processing OneConnect.typeFinder dataName: "+dataName+
                    ". Invalid or name not found in BodyMetadata");
        } else {
            return metadataList.get(0).getType();
        }
    }


}
