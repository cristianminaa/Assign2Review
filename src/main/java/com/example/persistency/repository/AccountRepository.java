package com.example.persistency.repository;
import java.util.Optional;
import jakarta.validation.constraints.Null;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.persistency.model.Account;
import org.springframework.stereotype.Repository;


@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByPhoneNumber(String phoneNumber);
}
