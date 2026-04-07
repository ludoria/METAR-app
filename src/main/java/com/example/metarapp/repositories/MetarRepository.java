package com.example.metarapp.repositories;

import com.example.metarapp.entities.MetarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MetarRepository extends JpaRepository<MetarEntity, Long>{

    Optional<MetarEntity> findByIcaoCode(String icaoCode);
}
