package com.example.lab_4.dao.impl;

import com.example.lab_4.dao.LogDAO;
import com.example.lab_4.dto.LogDTO;
import lombok.RequiredArgsConstructor;
import org.jooq.DSLContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

import static com.example.jooq.Tables.LOGS;

@Repository
@RequiredArgsConstructor
public class LogDAOImpl implements LogDAO {
    private final DSLContext context;
    @Override
    public void insert(LogDTO logDTO) {
        context.insertInto(LOGS,
                        LOGS.ENTITY,
                        LOGS.ACTION,
                        LOGS.CHANGE_ATTRIBUTES,
                        LOGS.CHANGE_TIME
                ).values(
                        logDTO.getEntity(),
                        logDTO.getAction().name(),
                        logDTO.getChangeAttributes(),
                        LocalDateTime.now()
        ).execute();
    }

    @Override
    public Page<LogDTO> getAll(Pageable pageable) {
        return new PageImpl<>(context.selectFrom(LOGS)
                .orderBy(LOGS.CHANGE_TIME.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() * 2)
                .fetchInto(LogDTO.class),
                pageable,
                Long.MAX_VALUE);
    }
}
