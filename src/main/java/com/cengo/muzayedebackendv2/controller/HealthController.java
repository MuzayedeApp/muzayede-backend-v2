package com.cengo.muzayedebackendv2.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    private final Logger logger = LoggerFactory.getLogger(HealthController.class);

    @GetMapping
    public void healthCheck() {
        logger.info("System is up and running.");
    }
}
