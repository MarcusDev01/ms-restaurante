package com.github.MarcusDev01.ms.restaurante.controller;


import com.github.MarcusDev01.ms.restaurante.dto.ReservaDTO;
import com.github.MarcusDev01.ms.restaurante.services.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> getAllReservas(){
        List<ReservaDTO> reserva = reservaService.findAllreserva();

        return ResponseEntity.ok(reserva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> createReserva(@RequestBody @Valid ReservaDTO reservaDTO){
        reservaDTO = reservaService.saveReserva(reservaDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(reservaDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(reservaDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaDTO> updateReserva(@PathVariable Long id, @RequestBody @Valid ReservaDTO reservaDTO) {

        reservaDTO = reservaService.updateReserva(id, reservaDTO);

        return ResponseEntity.ok(reservaDTO);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservaById(@PathVariable Long id){

        reservaService.deleteReservaById(id);

        return ResponseEntity.noContent().build();
    }


}
