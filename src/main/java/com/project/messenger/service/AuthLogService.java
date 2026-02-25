package com.project.messenger.service;

import com.project.messenger.entity.AuthLog;
import com.project.messenger.enums.AuthLogEnum;
import com.project.messenger.repository.AuthLogRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class AuthLogService {

    private final AuthLogRepository authLogRepository;

    private static final int MAX_COUNT_LOG = 10_000;
    private static final int LIMIT = 5;

    @Transactional
    public void logEvent(String username, AuthLogEnum action,
                         String details){
        AuthLog log = new AuthLog();
        log.setUsername(username);
        log.setAction(action);
        log.setTimestamp(LocalDateTime.now());
        log.setDetails(details);

        if (authLogRepository.count() >= MAX_COUNT_LOG){
            authLogRepository.deleteOldestLogs(LIMIT);
        }

        authLogRepository.save(log);
    }

}
