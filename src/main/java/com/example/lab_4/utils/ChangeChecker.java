package com.example.lab_4.utils;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class ChangeChecker {
    public static <T> Map<String, Object> check(T oldObject, T newObject, Class<T> cls) {
        if (Objects.equals(oldObject, newObject)) {
            return Map.of();
        }
        if (oldObject == null) {
            return Arrays.stream(cls.getDeclaredFields())
                    .collect(Collectors.toMap(Field::getName, field -> {
                        try {
                            field.setAccessible(true);
                            return field.get(newObject);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    }));
        }
        if (newObject == null) {
            return null;
        }

        return Arrays.stream(cls.getDeclaredFields())
                .filter(field -> {
                    try {
                        field.setAccessible(true);
                        return !Objects.equals(field.get(oldObject), field.get(newObject));
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toMap(Field::getName, field -> {
                    try {
                        return field.get(newObject);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }));
    }
}
