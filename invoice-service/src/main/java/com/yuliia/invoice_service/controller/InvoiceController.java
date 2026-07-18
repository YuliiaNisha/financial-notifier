package com.yuliia.invoice_service.controller;

import com.yuliia.invoice_service.dto.CreateInvoiceRequestDto;
import com.yuliia.invoice_service.dto.InvoiceDto;
import com.yuliia.invoice_service.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    public final InvoiceService invoiceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvoiceDto create(@RequestBody CreateInvoiceRequestDto requestDto) {
        return invoiceService.createInvoice(requestDto);
    }
}
