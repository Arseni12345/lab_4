package com.example.lab_4.logger;

public interface LoggerAudit {
    void create(String entityName, Object object);
    <T> void update(String entityName, T oldObject, T newObject);
    void delete(String entityName, Long id);
}
