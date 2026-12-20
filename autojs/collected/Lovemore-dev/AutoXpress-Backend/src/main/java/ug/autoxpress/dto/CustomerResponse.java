package ug.autoxpress.dto;

import ug.autoxpress.model.Customer;
import ug.autoxpress.model.CustomerType;

public record CustomerResponse(
        Long id,
        CustomerType customerType,
        String fullName,
        String phone,
        String email,
        int creditDays
) {
    public static CustomerResponse from(Customer c) {
        return new CustomerResponse(
                c.getId(),
                c.getCustomerType(),
                c.getFullName(),
                c.getPhone(),
                c.getEmail(),
                c.getCreditDays()
        );
    }
}
