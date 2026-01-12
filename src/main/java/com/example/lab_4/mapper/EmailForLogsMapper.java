package com.example.lab_4.mapper;

import com.example.jooq.tables.pojos.EmailForLogs;
import com.example.lab_4.dto.EmailForLogsDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmailForLogsMapper {
    EmailForLogsDTO toDTO(EmailForLogs email);
    EmailForLogs toPojo(EmailForLogsDTO email);
}
