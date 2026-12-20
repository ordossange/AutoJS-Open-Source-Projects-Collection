
package com.autoxpress.service;

import com.autoxpress.entity.Employee;
import com.autoxpress.entity.EmployeeRole;
import com.autoxpress.entity.UserAccount;
import com.autoxpress.entity.UserRole;

import com.autoxpress.exception.BadRequestException;
import com.autoxpress.exception.ResourceNotFoundException;

import com.autoxpress.repository.EmployeeRepository;
import com.autoxpress.repository.UserAccountRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserAccountService {

    private final UserAccountRepository userAccountRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public UserAccountService(
            UserAccountRepository userAccountRepository,
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {

        this.userAccountRepository = userAccountRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create user account
    @Transactional
    public UserAccount createUserAccount(UserAccount userAccount) {

        if (userAccount.getEmployee() == null ||
                userAccount.getEmployee().getEmployeeId() == null) {
            throw new BadRequestException("Employee ID is required");
        }

        if (userAccount.getUsername() == null ||
                userAccount.getUsername().isBlank()) {
            throw new BadRequestException("Username is required");
        }

        if (userAccount.getPassword() == null ||
                userAccount.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }

        if (userAccount.getRole() == null) {
            throw new BadRequestException("User role is required");
        }

        if (userAccountRepository.existsByUsername(
                userAccount.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        Integer employeeId =
                userAccount.getEmployee().getEmployeeId();

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + employeeId));

        boolean roleMatches = switch (userAccount.getRole()) {
            case ADMIN -> employee.getRole() == EmployeeRole.ADMIN;
            case SALES_ATTENDANT ->
                    employee.getRole() == EmployeeRole.SALES_ATTENDANT;
        };

        if (!roleMatches) {
            throw new BadRequestException(
                    "User role does not match employee role");
        }

        userAccount.setEmployee(employee);

        // Encode password before saving
        userAccount.setPassword(
                passwordEncoder.encode(userAccount.getPassword()));

        return userAccountRepository.save(userAccount);
    }
}
