package com.inframind.repository;

import com.inframind.entity.AnomalyLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AnomalyLogRepository extends JpaRepository<AnomalyLog, Long> {

    Optional<AnomalyLog>
    findTopByServerNameOrderByDetectedAtDesc(String serverName);

}