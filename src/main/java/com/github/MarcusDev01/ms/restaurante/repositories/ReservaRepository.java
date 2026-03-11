package com.github.MarcusDev01.ms.restaurante.repositories;

import com.github.MarcusDev01.ms.restaurante.entities.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
