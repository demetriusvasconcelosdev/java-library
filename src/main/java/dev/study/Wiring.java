package dev.study;
import dev.study.application.CatalogService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class Wiring {
    @Bean
    CatalogService service() { return new CatalogService(); }
}
