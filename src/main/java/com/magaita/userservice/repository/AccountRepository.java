package com.magaita.userservice.repository;

import com.magaita.userservice.entity.Account;
import com.magaita.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {

    Optional<Account> findByAccountNumber(String accountNumber);
    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> findByUser(User user);

}
