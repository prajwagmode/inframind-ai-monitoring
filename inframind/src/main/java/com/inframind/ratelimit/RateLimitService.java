package com.inframind.ratelimit;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimitService {

    private static final long WINDOW_SIZE = 60; // seconds

    private final Map<String, RequestWindow> requestCounts = new ConcurrentHashMap<>();

    public boolean isAllowed(String key, int maxRequests) {

        long currentTime = Instant.now().getEpochSecond();

        requestCounts.putIfAbsent(key, new RequestWindow(0, currentTime));

        RequestWindow window = requestCounts.get(key);

        synchronized (window) {

            if (currentTime - window.startTime > WINDOW_SIZE) {
                window.startTime = currentTime;
                window.requestCount = 0;
            }

            window.requestCount++;

            return window.requestCount <= maxRequests;
        }
    }

    private static class RequestWindow {
        int requestCount;
        long startTime;

        RequestWindow(int requestCount, long startTime) {
            this.requestCount = requestCount;
            this.startTime = startTime;
        }
    }
}