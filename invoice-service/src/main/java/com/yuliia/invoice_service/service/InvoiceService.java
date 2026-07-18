package com.yuliia.invoice_service.service;

import com.yuliia.invoice_service.dto.CreateInvoiceRequestDto;
import com.yuliia.invoice_service.dto.InvoiceDto;

public interface InvoiceService {
    InvoiceDto createInvoice(CreateInvoiceRequestDto request);
}
