package com.yuliia.invoice_service.dto;

import java.math.BigDecimal;

public record CreateInvoiceRequestDto(
        String customer,
        BigDecimal amount
) {
}
