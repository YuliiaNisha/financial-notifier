package com.yuliia.notification_service.events.consumer;

import com.yuliia.notification_service.events.InvoiceCreatedEvent;
import com.yuliia.notification_service.notification.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceEventConsumerImpl implements InvoiceEventConsumer {
    private static final String INVOICE_CREATED = "invoice-created";
    private static final String NOTIFICATION_GROUP = "notification-group";
    private final NotificationService notificationService;

    @KafkaListener(
            topics = INVOICE_CREATED,
            groupId = NOTIFICATION_GROUP
    )
    @Override
    public void listen(InvoiceCreatedEvent invoiceCreatedEvent) {
        notificationService.notify("Received invoice #: " + invoiceCreatedEvent.invoiceId()
        + " for customer: " + invoiceCreatedEvent.customer()
                + " and amount " + invoiceCreatedEvent.amount()
        );
    }
}
