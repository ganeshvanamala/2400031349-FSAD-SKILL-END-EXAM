package klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import klef.fsad.exam.model.invoice;

public interface invoicerepository extends JpaRepository<invoice, Integer> {
    // No code needed (CRUD already available)
}

