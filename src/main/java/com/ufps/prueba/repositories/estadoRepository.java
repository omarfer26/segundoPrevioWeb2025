package com.ufps.prueba.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ufps.prueba.entities.*;

public interface estadoRepository extends JpaRepository<estado, Integer> {
}
