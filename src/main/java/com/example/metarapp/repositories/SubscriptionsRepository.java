package com.example.metarapp.repositories;

import com.example.metarapp.entities.SubscriptionsEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionsRepository extends JpaRepository<SubscriptionsEntity, Long> {
    Optional<SubscriptionsEntity> findByIcaoCode(String icaoCode);

    @Transactional // Ensures the database changes are committed
    @Modifying
    void deleteByIcaoCode(String icaoCode);
}
