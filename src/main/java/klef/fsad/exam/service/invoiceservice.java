package klef.fsad.exam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import klef.fsad.exam.model.invoice;
import klef.fsad.exam.repository.invoicerepository;

@Service  // BUSINESS LOGIC LAYER
public class invoiceservice {

    @Autowired
    private invoicerepository repo;

    // ADD INVOICE (POST)
    public invoice addInvoice(invoice invoice) {
        return repo.save(invoice);
    }

    // GET ALL INVOICES
    public List<invoice> getAllInvoices() {
        return repo.findAll();
    }
}