package ug.autoxpress.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ug.autoxpress.model.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByPhone(String phone);
}
