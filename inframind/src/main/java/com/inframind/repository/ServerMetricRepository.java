package com.inframind.repository;

import com.inframind.entity.ServerMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServerMetricRepository extends JpaRepository<ServerMetric, Long> {

    List<ServerMetric> findByServerName(String serverName);
    List<ServerMetric> findTop10ByServerNameOrderByTimestampDesc(String serverName);


}