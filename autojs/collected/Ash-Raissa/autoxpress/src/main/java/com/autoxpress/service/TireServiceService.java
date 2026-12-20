
package com.autoxpress.service;

import com.autoxpress.entity.TireService;
import com.autoxpress.entity.Customer;
import com.autoxpress.entity.Product;
import com.autoxpress.entity.Employee;

import com.autoxpress.exception.ResourceNotFoundException;
import com.autoxpress.exception.BadRequestException;

import com.autoxpress.repository.EmployeeRepository;
import com.autoxpress.repository.TireServiceRepository;
import com.autoxpress.repository.CustomerRepository;
import com.autoxpress.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TireServiceService {

    private final TireServiceRepository tireServiceRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final EmployeeRepository employeeRepository;

    public TireServiceService(
            TireServiceRepository tireServiceRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            EmployeeRepository employeeRepository) {

        this.tireServiceRepository = tireServiceRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.employeeRepository = employeeRepository;
    }

    // Create tire service
    public TireService createTireService(TireService tireService) {

        if (tireService.getCustomer() == null ||
                tireService.getCustomer().getCustomerId() == null) {
            throw new BadRequestException("Customer ID is required");
        }

        if (tireService.getProduct() == null ||
                tireService.getProduct().getProductId() == null) {
            throw new BadRequestException("Product ID is required");
        }

        if (tireService.getEmployee() == null ||
                tireService.getEmployee().getEmployeeId() == null) {
            throw new BadRequestException("Employee ID is required");
        }

        Integer customerId = tireService.getCustomer().getCustomerId();
        Integer productId = tireService.getProduct().getProductId();
        Integer employeeId = tireService.getEmployee().getEmployeeId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + customerId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeId));

        tireService.setCustomer(customer);
        tireService.setProduct(product);
        tireService.setEmployee(employee);

        return tireServiceRepository.save(tireService);
    }

    // Get all tire services
    public List<TireService> getAllTireServices() {
        return tireServiceRepository.findAll();
    }

    // Get tire service by ID
    public TireService getTireServiceById(Integer id) {
        return tireServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tire service not found with ID: " + id));
    }

    // Update tire service
    public TireService updateTireService(
            Integer id, TireService updatedService) {

        TireService existingService = getTireServiceById(id);

        if (updatedService.getCustomer() == null ||
                updatedService.getCustomer().getCustomerId() == null) {
            throw new BadRequestException("Customer ID is required");
        }

        if (updatedService.getProduct() == null ||
                updatedService.getProduct().getProductId() == null) {
            throw new BadRequestException("Product ID is required");
        }

        if (updatedService.getEmployee() == null ||
                updatedService.getEmployee().getEmployeeId() == null) {
            throw new BadRequestException("Employee ID is required");
        }

        Integer customerId = updatedService.getCustomer().getCustomerId();
        Integer productId = updatedService.getProduct().getProductId();
        Integer employeeId = updatedService.getEmployee().getEmployeeId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + customerId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + productId));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeId));

        existingService.setCustomer(customer);
        existingService.setProduct(product);
        existingService.setEmployee(employee);
        existingService.setServiceDescription(
                updatedService.getServiceDescription());
        existingService.setServiceDate(updatedService.getServiceDate());
        existingService.setServiceCost(updatedService.getServiceCost());

        return tireServiceRepository.save(existingService);
    }

    // Delete tire service
    public void deleteTireService(Integer id) {
        TireService tireService = getTireServiceById(id);
        tireServiceRepository.delete(tireService);
    }
}
