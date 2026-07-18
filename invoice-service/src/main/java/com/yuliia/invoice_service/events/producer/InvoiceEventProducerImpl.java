package com.yuliia.invoice_service.events.producer;

import com.yuliia.invoice_service.events.InvoiceCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceEventProducerImpl implements InvoiceEventProducer {
    public static final String INVOICE_CREATED = "invoice-created";
    private final KafkaTemplate<String, InvoiceCreatedEvent> kafkaTemplate;

    @Override
    public void sendInvoiceCreatedEvent(InvoiceCreatedEvent event) {

        kafkaTemplate.send(INVOICE_CREATED, event);
    }
}
