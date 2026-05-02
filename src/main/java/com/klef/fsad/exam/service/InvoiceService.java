package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    // -----------------------------------------------
    // ADD Invoice (POST)
    // -----------------------------------------------
    public Invoice addInvoice(Invoice invoice) {
        // Validate Invoice ID is not null
        if (invoice.getInvoiceId() == null || invoice.getInvoiceId().isEmpty()) {
            throw new RuntimeException("Invoice ID must be provided manually and cannot be null!");
        }
        // Check if Invoice ID already exists
        if (invoiceRepository.existsById(invoice.getInvoiceId())) {
            throw new RuntimeException("Invoice with ID '" + invoice.getInvoiceId() + "' already exists!");
        }
        return invoiceRepository.save(invoice);
    }

    // -----------------------------------------------
    // GET All Invoices (GET)
    // -----------------------------------------------
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    // -----------------------------------------------
    // GET Invoice by ID (GET)
    // -----------------------------------------------
    public Invoice getInvoiceById(String invoiceId) {
        Optional<Invoice> invoice = invoiceRepository.findById(invoiceId);
        if (invoice.isPresent()) {
            return invoice.get();
        } else {
            throw new RuntimeException("Invoice not found with ID: " + invoiceId);
        }
    }

    // -----------------------------------------------
    // GET Invoices by Status (GET)
    // -----------------------------------------------
    public List<Invoice> getInvoicesByStatus(String status) {
        return invoiceRepository.findByStatus(status);
    }
}
