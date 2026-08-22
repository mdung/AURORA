package com.aurora.bank.collection;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/collections")
public class CollectionController {

    private final CollectionRepository collectionRepository;
    private final VirtualAccountRepository virtualAccountRepository;
    private final InvoiceRepository invoiceRepository;

    public CollectionController(
            CollectionRepository collectionRepository,
            VirtualAccountRepository virtualAccountRepository,
            InvoiceRepository invoiceRepository
    ) {
        this.collectionRepository = collectionRepository;
        this.virtualAccountRepository = virtualAccountRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @GetMapping
    public ApiResponse<List<Collection>> getCollections() {
        return ApiResponse.ok(collectionRepository.findAll());
    }

    @GetMapping("/virtual-accounts")
    public ApiResponse<List<VirtualAccount>> getVirtualAccounts() {
        return ApiResponse.ok(virtualAccountRepository.findAll());
    }

    @GetMapping("/invoices")
    public ApiResponse<List<Invoice>> getInvoices() {
        return ApiResponse.ok(invoiceRepository.findAll());
    }
}
