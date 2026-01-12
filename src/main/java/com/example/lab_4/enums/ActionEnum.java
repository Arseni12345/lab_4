package com.example.lab_4.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ActionEnum {
    CREATE("Создание"),
    UPDATE("Обновление"),
    DELETE("Удаление");
    private final String description;
}
