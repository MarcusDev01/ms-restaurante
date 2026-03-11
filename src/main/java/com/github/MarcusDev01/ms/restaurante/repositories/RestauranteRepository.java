package com.github.MarcusDev01.ms.restaurante.repositories;

import com.github.MarcusDev01.ms.restaurante.entities.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
