package com.project.messenger.repository;

import com.project.messenger.entity.AuthLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AuthLogRepository extends JpaRepository<AuthLog,Integer> {

    @Modifying
    @Query(value = "DELETE FROM auth_logs WHERE id <= (" +
            "SELECT id FROM (" +
            "    SELECT id FROM auth_logs ORDER BY id ASC LIMIT :limit" +
            ") as temp ORDER BY id DESC LIMIT 1)",
            nativeQuery = true)
    void deleteOldestLogs(@Param("limit") int limit);
}
