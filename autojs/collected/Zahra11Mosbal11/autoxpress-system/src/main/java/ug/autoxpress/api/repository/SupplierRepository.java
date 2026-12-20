package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.api.model.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
