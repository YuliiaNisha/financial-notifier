package com.yuliia.invoice_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record InvoiceDto(
        Long id,

        String customer,

        BigDecimal amount,

        LocalDateTime createdAt
) {
}
