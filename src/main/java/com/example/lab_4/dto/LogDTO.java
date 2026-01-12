package com.example.lab_4.dto;

import com.example.lab_4.enums.ActionEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogDTO {
    private String entity;
    private LocalDateTime changeTime;
    private ActionEnum action;
    private String changeAttributes;
}
