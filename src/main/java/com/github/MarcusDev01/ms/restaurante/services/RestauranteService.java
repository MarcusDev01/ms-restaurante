package com.github.MarcusDev01.ms.restaurante.services;

import com.github.MarcusDev01.ms.restaurante.dto.RestauranteDTO;
import com.github.MarcusDev01.ms.restaurante.entities.Restaurante;
import com.github.MarcusDev01.ms.restaurante.exceptions.DatabaseException;
import com.github.MarcusDev01.ms.restaurante.exceptions.ResourceNotFoundException;
import com.github.MarcusDev01.ms.restaurante.repositories.RestauranteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository restauranteRepository;


    @Transactional(readOnly = true)
    public List<RestauranteDTO> findAllRestaurantes(){
            List<Restaurante> restaurantes = restauranteRepository.findAll();

        return restaurantes.stream().map(RestauranteDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public RestauranteDTO findRestauranteById(Long id){
        Restaurante restaurante = restauranteRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("recurso nao encontrado. ID: "+id));

        return new RestauranteDTO(restaurante);
    }

    @Transactional(readOnly = true)
    public RestauranteDTO saveRestaurante(RestauranteDTO restauranteDTO){
        try{
            Restaurante restaurante = new Restaurante();
            copyDtoToRestaurante(restauranteDTO, restaurante);
            restaurante = restauranteRepository.save(restaurante);
            return new RestauranteDTO(restaurante);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("nao foi possivel salvar o restaurante");
        }
    }

    @Transactional
    public RestauranteDTO updateRestaurante(Long id, RestauranteDTO restauranteDTO){

        try {
            Restaurante restaurante = restauranteRepository.getReferenceById(id);
            copyDtoToRestaurante(restauranteDTO, restaurante);
            restaurante = restauranteRepository.save(restaurante);
            return new RestauranteDTO(restaurante);
        }catch (EntityNotFoundException e){
            throw new ResourceNotFoundException("Recurso nao encontrado. ID:"+id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("nao é possivel salvar o restaurante");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void deleteRestauranteById(Long id){
        if(!restauranteRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso nao enocntrado. ID: "+ id);
        }

        restauranteRepository.deleteById(id);
    }

    private void copyDtoToRestaurante(RestauranteDTO restauranteDTO, Restaurante restaurante) {

        restaurante.setNome(restauranteDTO.getNome());
        restaurante.setEndereco(restauranteDTO.getEndereco());
        restaurante.setCidade(restauranteDTO.getCidade());
        restaurante.setUf(restauranteDTO.getUf());

    }
}
