
package com.autoxpress.repository;

import com.autoxpress.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Integer> {

    // Find user account by username
    Optional<UserAccount> findByUsername(String username);

    // Check whether a username already exists
    boolean existsByUsername(String username);
}
