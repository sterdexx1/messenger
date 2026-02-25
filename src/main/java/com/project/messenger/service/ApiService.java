package com.project.messenger.service;

import com.project.messenger.entity.AuthLog;
import com.project.messenger.exception.LogNotFoundException;
import com.project.messenger.repository.AuthLogRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ApiService {

    private final AuthLogRepository authLogRepository;

    public List<AuthLog> getAuthLogInfo() {
        return authLogRepository.findAll();
    }

    public AuthLog getAuthLogInfoById(Integer id) {
        return authLogRepository.findById(id).orElseThrow(() ->
                new LogNotFoundException("Лог с id: " + id + " отсутствует"));
    }
}
