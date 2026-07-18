package com.yuliia.notification_service.events;

import java.math.BigDecimal;

public record InvoiceCreatedEvent(
        Long invoiceId,
        String customer,
        BigDecimal amount,
        String createdAt
) {
}
