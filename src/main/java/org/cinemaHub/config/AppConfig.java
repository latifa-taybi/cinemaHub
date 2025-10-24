package org.cinemaHub.config;

import org.springframework.context.annotation.*;


import org.springframework.stereotype.Controller;

@Configuration
@ComponentScan(
        basePackages = "org.cinemaHub",
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = Controller.class
        )
)
public class AppConfig {
    // Configuration services, repositories, etc.
}