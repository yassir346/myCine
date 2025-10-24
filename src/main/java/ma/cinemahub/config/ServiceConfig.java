package ma.cinemahub.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"ma.cinemahub.service"}) // Scan for @Service
public class ServiceConfig {
}