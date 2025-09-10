package com.mcavus.portfoy.account.repository;

import com.mcavus.portfoy.account.domain.Account;
import com.mcavus.portfoy.account.domain.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByUserIdAndAccountType(Long userId, AccountType accountType);
    List<Account> findByUserId(Long userId);
}
