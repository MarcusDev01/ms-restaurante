package com.github.MarcusDev01.ms.restaurante.controller;

import com.github.MarcusDev01.ms.restaurante.dto.RestauranteDTO;
import com.github.MarcusDev01.ms.restaurante.services.RestauranteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/restaurante")
public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;

    @GetMapping
    public ResponseEntity<List<RestauranteDTO>> getAllRestaurantes(){
        List<RestauranteDTO> list = restauranteService.findAllRestaurantes();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestauranteDTO>getRestauranteById(@PathVariable Long id){
        RestauranteDTO restauranteDTO = restauranteService.findRestauranteById(id);
        return ResponseEntity.ok(restauranteDTO);
    }

    @PostMapping
    public ResponseEntity<RestauranteDTO>createRestaurante(@RequestBody @Valid RestauranteDTO restauranteDTO){
        restauranteDTO = restauranteService.saveRestaurante(restauranteDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(restauranteDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(restauranteDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestauranteDTO> updateRestaurante(@PathVariable Long id,
                                                    @RequestBody @Valid RestauranteDTO restauranteDTO){

        restauranteDTO = restauranteService.updateRestaurante(id, restauranteDTO);

        return ResponseEntity.ok(restauranteDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurante(@PathVariable Long id){

        restauranteService.deleteRestauranteById(id);

        return ResponseEntity.noContent().build();
    }


}
