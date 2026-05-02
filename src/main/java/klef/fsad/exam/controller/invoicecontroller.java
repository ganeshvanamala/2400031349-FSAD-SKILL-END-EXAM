package klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import fsad.exam.model.invoice;
import fsad.exam.service.invoiceservice;

@RestController
@RequestMapping("/invoice")
public class invoicecontroller {

    @Autowired
    private invoiceservice service;

    // POST → Add Invoice
    @PostMapping("/add")
    public invoice addInvoice(@RequestBody invoice invoice) {
        return service.addInvoice(invoice);
    }

    // GET → Fetch all invoices
    @GetMapping("/all")
    public List<invoice> getInvoices() {
        return service.getAllInvoices();
    }
}