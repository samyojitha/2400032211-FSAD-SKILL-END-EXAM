package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {

    // Invoice ID must be provided manually (not auto-generated)
    @Id
    @Column(name = "invoice_id", nullable = false)
    private String invoiceId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "description")
    private String description;

    // -------------------------
    // Constructors
    // -------------------------
    public Invoice() {}

    public Invoice(String invoiceId, String name, LocalDate date,
                   String status, Double amount, String customerName, String description) {
        this.invoiceId    = invoiceId;
        this.name         = name;
        this.date         = date;
        this.status       = status;
        this.amount       = amount;
        this.customerName = customerName;
        this.description  = description;
    }

    // -------------------------
    // Getters & Setters
    // -------------------------
    public String getInvoiceId()               { return invoiceId; }
    public void   setInvoiceId(String id)      { this.invoiceId = id; }

    public String getName()                    { return name; }
    public void   setName(String name)         { this.name = name; }

    public LocalDate getDate()                 { return date; }
    public void      setDate(LocalDate date)   { this.date = date; }

    public String getStatus()                  { return status; }
    public void   setStatus(String status)     { this.status = status; }

    public Double getAmount()                  { return amount; }
    public void   setAmount(Double amount)     { this.amount = amount; }

    public String getCustomerName()                      { return customerName; }
    public void   setCustomerName(String customerName)   { this.customerName = customerName; }

    public String getDescription()                       { return description; }
    public void   setDescription(String description)     { this.description = description; }

    @Override
    public String toString() {
        return "Invoice{" +
               "invoiceId='" + invoiceId + '\'' +
               ", name='" + name + '\'' +
               ", date=" + date +
               ", status='" + status + '\'' +
               ", amount=" + amount +
               ", customerName='" + customerName + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
