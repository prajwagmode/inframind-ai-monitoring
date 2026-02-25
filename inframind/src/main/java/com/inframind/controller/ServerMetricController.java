package com.inframind.controller;

import com.inframind.entity.ServerMetric;
import com.inframind.service.ServerMetricService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metrics")
public class ServerMetricController {

    private final ServerMetricService service;

    public ServerMetricController(ServerMetricService service) {
        this.service = service;
    }

    // 🔹 ADMIN ONLY → Create metric (AI auto-evaluates internally)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ServerMetric createMetric(@RequestBody ServerMetric metric) {
        return service.saveMetric(metric);
    }

    // 🔹 USER + ADMIN → Read all metrics
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    public List<ServerMetric> getAllMetrics() {
        return service.getAllMetrics();
    }

    // 🔹 USER + ADMIN → Read metrics by server
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{serverName}")
    public List<ServerMetric> getMetricsByServer(@PathVariable String serverName) {
        return service.getMetricsByServer(serverName);
    }

    // 🔹 USER + ADMIN → Paginated view
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/paginated")
    public Page<ServerMetric> getPaginatedMetrics(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getMetricsPaginated(page, size);
    }
}