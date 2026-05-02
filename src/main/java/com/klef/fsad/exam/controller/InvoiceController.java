package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    // ================================================
    // POST - Add Invoice
    // URL: POST http://localhost:8080/api/invoices/add
    // ================================================
    @PostMapping("/add")
    public ResponseEntity<?> addInvoice(@RequestBody Invoice invoice) {
        try {
            Invoice saved = invoiceService.addInvoice(invoice);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // ================================================
    // GET - Get All Invoices
    // URL: GET http://localhost:8080/api/invoices/all
    // ================================================
    @GetMapping("/all")
    public ResponseEntity<?> getAllInvoices() {
        try {
            List<Invoice> invoices = invoiceService.getAllInvoices();
            return new ResponseEntity<>(invoices, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ================================================
    // GET - Get Invoice by ID
    // URL: GET http://localhost:8080/api/invoices/{id}
    // ================================================
    @GetMapping("/{invoiceId}")
    public ResponseEntity<?> getInvoiceById(@PathVariable String invoiceId) {
        try {
            Invoice invoice = invoiceService.getInvoiceById(invoiceId);
            return new ResponseEntity<>(invoice, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // ================================================
    // GET - Get Invoices by Status
    // URL: GET http://localhost:8080/api/invoices/status/{status}
    // ================================================
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getInvoicesByStatus(@PathVariable String status) {
        try {
            List<Invoice> invoices = invoiceService.getInvoicesByStatus(status);
            return new ResponseEntity<>(invoices, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
