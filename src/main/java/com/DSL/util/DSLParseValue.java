package com.DSL.util;

import com.DSL.dsl.DSLParseException;

public class DSLParseValue {
    public String parseValue(String value) {
        String[] parts = value.split(":", 2);
        if (parts.length != 2) {
            throw new DSLParseException("非法 DSL 行: " + value);
        }
        return parts[1].trim();
    }
    public String parseKey(String value) {
        String[] parts = value.split(":", 2);
        if (parts.length != 2) {
            throw new DSLParseException("非法 DSL 行: " + value);
        }
        return parts[0].trim();
    }
}
