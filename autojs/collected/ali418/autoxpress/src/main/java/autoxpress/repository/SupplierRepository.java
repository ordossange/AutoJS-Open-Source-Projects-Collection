package autoxpress.repository;

import autoxpress.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already have save, findAll, findById ... we write nothing
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
}
