package com.converter.model;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class DataRecord {

    private final Map<String, String> fields;

    public DataRecord() {
        this.fields = new LinkedHashMap<>();
    }

    public DataRecord(final Map<String, String> initialFields) {
        this.fields = new LinkedHashMap<>(initialFields);
    }

    public Map<String, String> getFields() {
        return new LinkedHashMap<>(fields);
    }

    public void setField(final String key, final String value) {
        fields.put(key, value);
    }

    public String getField(final String key) {
        return fields.get(key);
    }

    public boolean hasField(final String key) {
        return fields.containsKey(key);
    }

    public int size() {
        return fields.size();
    }

    public boolean isEmpty() {
        return fields.isEmpty();
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DataRecord that = (DataRecord) o;
        return Objects.equals(fields, that.fields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields);
    }

    @Override
    public String toString() {
        return "DataRecord{" + fields + "}";
    }
}
