package com.apostas.api.repository;

import com.apostas.api.entity.Apostador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApostadorRepository extends JpaRepository<Apostador, Long> {

    Optional<Apostador> findByEmail(String email);
}
