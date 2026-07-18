package com.yuliia.notification_service.events.consumer;

import com.yuliia.notification_service.events.InvoiceCreatedEvent;

public interface InvoiceEventConsumer {
    void listen(InvoiceCreatedEvent invoiceCreatedEvent);
}
