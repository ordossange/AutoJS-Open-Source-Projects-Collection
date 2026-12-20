
package com.autoxpress.service;

import com.autoxpress.entity.Supplier;
import com.autoxpress.exception.ResourceNotFoundException;
import com.autoxpress.repository.SupplierRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    // Create supplier
    public Supplier saveSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    // Get all suppliers
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // Get supplier by ID
    public Optional<Supplier> getSupplierById(Integer id) {
        return supplierRepository.findById(id);
    }

    // Update supplier
    public Supplier updateSupplier(Integer id, Supplier supplier) {

        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Supplier not found with ID: " + id));

        existingSupplier.setSupplierName(supplier.getSupplierName());
        existingSupplier.setCountry(supplier.getCountry());
        existingSupplier.setPhone(supplier.getPhone());

        return supplierRepository.save(existingSupplier);
    }

    // Delete supplier
    public void deleteSupplier(Integer id) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Supplier not found with ID: " + id));

        supplierRepository.delete(supplier);
    }
}
