package com.ufps.prueba.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ufps.prueba.entities.*;

public interface solicitudRepository extends JpaRepository<solicitud, Integer> {
}
