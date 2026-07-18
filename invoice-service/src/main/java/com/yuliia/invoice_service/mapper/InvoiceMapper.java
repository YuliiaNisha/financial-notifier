package com.yuliia.invoice_service.mapper;

import com.yuliia.invoice_service.config.MapperConfig;
import com.yuliia.invoice_service.dto.CreateInvoiceRequestDto;
import com.yuliia.invoice_service.dto.InvoiceDto;
import com.yuliia.invoice_service.events.InvoiceCreatedEvent;
import com.yuliia.invoice_service.model.Invoice;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface InvoiceMapper {
    Invoice toModel(CreateInvoiceRequestDto requestDto);

    InvoiceDto toDto(Invoice invoice);

    @Mapping(source = "id", target = "invoiceId")
    InvoiceCreatedEvent toInvoiceCreatedEvent(Invoice invoice);
}
