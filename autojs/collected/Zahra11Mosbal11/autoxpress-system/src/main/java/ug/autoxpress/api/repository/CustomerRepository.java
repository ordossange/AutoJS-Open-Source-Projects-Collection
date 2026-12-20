package ug.autoxpress.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.api.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
