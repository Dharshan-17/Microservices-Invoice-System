package com.api.gateway.config;

import com.api.gateway.dto.ProductRequest;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
public class KafkaConfig {

    @Bean
    public ProducerFactory<String, ProductRequest> productRequestProducerFactory(KafkaProperties properties) {
        return new DefaultKafkaProducerFactory<>(properties.buildProducerProperties());
    }

    @Bean
    public KafkaTemplate<String, ProductRequest> kafkaTemplate(
            ProducerFactory<String, ProductRequest> productRequestProducerFactory) {
        return new KafkaTemplate<>(productRequestProducerFactory);
    }
}