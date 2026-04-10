package com.educenter.educenterback.emitter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mosofty.rh.dto.request.CompanyCreationMessage;
import com.mosofty.rh.kafka.KafkaEvent;
import com.mosofty.rh.service.CompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyCreationConsumer {
    private final CompanyService companyService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "${spring.kafka.topic.company-creation}",
            groupId = "${spring.kafka.consumer.group-id}",
            autoStartup = "${listen.auto.start:true}",
            properties = {"auto.offset.reset=earliest"})
    public void listen(ConsumerRecord<String, String> record) {
        try {
            log.info("Message received via Kafka from topic 'company-creation-topic': {}", record.value());

            String messageJson = record.value();
            KafkaEvent<CompanyCreationMessage> kafkaEvent = objectMapper.readValue(
                    messageJson,
                    objectMapper.getTypeFactory().constructParametricType(KafkaEvent.class, CompanyCreationMessage.class)
            );

            CompanyCreationMessage payload = kafkaEvent.getPayload();

            companyService.createCompany(payload.getEmail());
            log.info("Company created successfully for email: {}", payload.getEmail());
        } catch (JsonProcessingException e) {
            log.error("Error parsing company creation message: {}", e.getMessage());
            throw new RuntimeException("Failed to parse message", e);
        } catch (Exception e) {
            log.error("Error processing company creation message from topic {}: {}",
                    record.topic(), e.getMessage());
            throw e;
        }
    }
}
