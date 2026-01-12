package com.example.lab_4.email;

import com.example.lab_4.dto.LogDTO;

import java.util.List;

public interface EmailSender {
    void sendMessage(List<String> to, LogDTO logDTO);
}
