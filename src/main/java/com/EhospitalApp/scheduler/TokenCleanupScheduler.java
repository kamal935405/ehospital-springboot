package com.EhospitalApp.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.EhospitalApp.service.UserActiveTokenService;

@Component
@EnableScheduling
public class TokenCleanupScheduler {
	

    @Autowired
    private UserActiveTokenService service;
    
    
    // runs every hour
    @Scheduled(fixedRateString = "${token.cleanup.rate:3600000}")
    public void cleanup() {
        long now = System.currentTimeMillis();
        long expiry = Long.parseLong(System.getProperty("token.expiry.millis", String.valueOf(24 * 60 * 60 * 1000L)));
        service.findAll().forEach(t -> {
            if (now - t.getLoginTime() > expiry) {
                service.deleteByMobile(t.getMobile());
            }
        });
    }

}
