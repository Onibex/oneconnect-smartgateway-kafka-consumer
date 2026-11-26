/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Consumer.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.sapavro.consumer.domain.utils;

import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;

@Component
public class SapTypeConverter {

    public Object sapTypeConverter(String type,Object object){
        Object ConvertedObject;
        switch (type) {
            case "long":
                ConvertedObject = sapLongConverter(object);
                break;
            case "double":
                ConvertedObject = sapDoubleConverter(object);
                break;
            case "int":
                ConvertedObject = sapIntegerConverter(object);
                break;
            case "string":
                ConvertedObject = sapStringConverter(object);
                break;
            case "float":
                ConvertedObject = sapFloatConverter(object);
                break;
            case "bytes":
                ConvertedObject = sapByteConverter(object);
                break;
            default:
                ConvertedObject = object;
                break;
        }
        return ConvertedObject;
    }

    public Long sapLongConverter(Object object) {
        if (object instanceof Long) {
            return ((Long) object).longValue();
        } else if (object instanceof Double) {
            return ((Double) object).longValue();
        } else if (object instanceof Float) {
            return ((Float) object).longValue();
        } else if (object instanceof Integer) {
            return ((Integer) object).longValue();
        } else if (object instanceof String) {
            return Long.valueOf((String) object);
        }
        throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to Long.");
    }

    public Float sapFloatConverter(Object object) {
        if (object instanceof Float) {
            return ((Float) object).floatValue();
        }
        if (object instanceof Long) {
            return ((Long) object).floatValue();
        } else if (object instanceof Double) {
            return ((Double) object).floatValue();
        } else if (object instanceof Integer) {
            return ((Integer) object).floatValue();
        } else if (object instanceof String) {
            return Float.valueOf((String) object);
        }
        throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to Float.");
    }

    public Integer sapIntegerConverter(Object object) {
        if (object instanceof Integer) {
            return ((Integer) object).intValue();
        } else if (object instanceof Long) {
            return ((Long) object).intValue();
        } else if (object instanceof Double) {
            return ((Double) object).intValue();
        } else if (object instanceof Integer) {
            return ((Integer) object).intValue();
        } else if (object instanceof Float) {
            return ((Float) object).intValue();
        } else if (object instanceof String) {
            return Integer.valueOf((String) object);
        }
        throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to Integer.");
    }

    public Double sapDoubleConverter(Object object) {
        if (object instanceof Long) {
            return ((Long) object).doubleValue();
        } else if (object instanceof Double) {
            return ((Double) object).doubleValue();
        } else if (object instanceof Float) {
            return ((Float) object).doubleValue();
        } else if (object instanceof Integer) {
            return ((Integer) object).doubleValue();
        } else if (object instanceof String) {
            return Double.valueOf((String) object);
        }
        throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to Double.");
    }

    public String sapStringConverter(Object object) {
        if (object instanceof Long) {
            return ((Long) object).toString();
        } else if (object instanceof Double) {
            return ((Double) object).toString();
        } else if (object instanceof Integer) {
            return ((Integer) object).toString();
        } else if (object instanceof Float) {
            return ((Float) object).toString();
        } else if (object instanceof Boolean) {
            return ((Boolean) object).toString();
        } else if (object instanceof Byte) {
            return ((Byte) object).toString();
        } else if (object instanceof Character) {
            return ((Character) object).toString();
        } else if (object instanceof String) {
            return object.toString();
        }
        throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to String.");
    }

    public ByteBuffer sapByteConverter(Object object) {
        byte value;

        if (object instanceof Byte) {
            value = (Byte) object;
        } else if (object instanceof Integer) {
            value = ((Integer) object).byteValue();
        } else if (object instanceof Long) {
            value = ((Long) object).byteValue();
        } else if (object instanceof Double) {
            value = ((Double) object).byteValue();
        } else if (object instanceof Float) {
            value = ((Float) object).byteValue();
        } else if (object instanceof String) {
            String str = ((String) object).trim();

            if (str.isEmpty()) {
                throw new NumberFormatException("Cannot convert empty String to byte.");
            }

            try {
                int parsed = Integer.parseInt(str);
                if (parsed < Byte.MIN_VALUE || parsed > Byte.MAX_VALUE) {
                    throw new NumberFormatException("Value out of byte range (-128 to 127): " + parsed);
                }
                value = (byte) parsed;
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Cannot convert String to byte: \"" + str + "\"");
            }
        } else {
            throw new ClassCastException("Cannot convert " + object.getClass().getName() + " to Byte.");
        }

        return ByteBuffer.wrap(new byte[]{ value });
    }
}
