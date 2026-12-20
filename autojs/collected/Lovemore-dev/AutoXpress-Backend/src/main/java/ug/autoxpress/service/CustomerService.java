package ug.autoxpress.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ug.autoxpress.dto.CreateCustomerRequest;
import ug.autoxpress.dto.CustomerResponse;
import ug.autoxpress.exception.ResourceNotFoundException;
import ug.autoxpress.model.Customer;
import ug.autoxpress.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest req) {
        String normalizedPhone = Customer.normalizePhone(req.phone());
        customerRepository.findByPhone(normalizedPhone).ifPresent(existing -> {
            throw new IllegalArgumentException("Customer already registered with phone: " + normalizedPhone);
        });

        Customer customer = new Customer(
                req.customerType(),
                req.fullName(),
                req.phone(),
                req.email()
        );
        Customer saved = customerRepository.save(customer);
        log.info("Created customer ID={} ({}) with {} credit days",
                saved.getId(), saved.getCustomerType(), saved.getCreditDays());
        return CustomerResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> listCustomers() {
        return customerRepository.findAll().stream()
                .map(CustomerResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public CustomerResponse getCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        return CustomerResponse.from(customer);
    }
}
