package com.yuliia.invoice_service.events.producer;

import com.yuliia.invoice_service.events.InvoiceCreatedEvent;

public interface InvoiceEventProducer {
    void sendInvoiceCreatedEvent(InvoiceCreatedEvent event);
}
