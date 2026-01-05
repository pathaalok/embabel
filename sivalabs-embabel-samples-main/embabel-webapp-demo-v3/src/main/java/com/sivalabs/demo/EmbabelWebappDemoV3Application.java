package com.sivalabs.demo;

import com.embabel.agent.config.annotation.EnableAgents;
import com.embabel.agent.config.annotation.LoggingThemes;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAgents(
    loggingTheme = LoggingThemes.STAR_WARS
)
public class EmbabelWebappDemoV3Application {

    public static void main(String[] args) {
        SpringApplication.run(EmbabelWebappDemoV3Application.class, args);
    }

}

