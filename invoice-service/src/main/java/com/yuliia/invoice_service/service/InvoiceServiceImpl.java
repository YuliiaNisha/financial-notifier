package com.yuliia.invoice_service.service;

import com.yuliia.invoice_service.dto.InvoiceDto;
import com.yuliia.invoice_service.events.producer.InvoiceEventProducer;
import com.yuliia.invoice_service.dto.CreateInvoiceRequestDto;
import com.yuliia.invoice_service.mapper.InvoiceMapper;
import com.yuliia.invoice_service.model.Invoice;
import com.yuliia.invoice_service.repository.InvoiceRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final InvoiceEventProducer invoiceProducer;
    private final InvoiceMapper invoiceMapper;

    @Override
    public InvoiceDto createInvoice(CreateInvoiceRequestDto request) {
        Invoice invoice = invoiceMapper.toModel(request);
        invoice.setCreatedAt(LocalDateTime.now());

        Invoice savedInvoice = invoiceRepository.save(
                invoice
        );

        invoiceProducer.sendInvoiceCreatedEvent(
                invoiceMapper.toInvoiceCreatedEvent(savedInvoice)
        );

        return invoiceMapper.toDto(savedInvoice);
    }
}
