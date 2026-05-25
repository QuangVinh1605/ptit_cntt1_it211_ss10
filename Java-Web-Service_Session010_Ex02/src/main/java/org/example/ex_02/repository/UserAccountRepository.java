package org.example.ex_02.repository;

import org.example.ex_02.model.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAccountRepository
        extends JpaRepository<UserAccount,Long> {

    Optional<UserAccount> findByUserId(Long userId);

}
