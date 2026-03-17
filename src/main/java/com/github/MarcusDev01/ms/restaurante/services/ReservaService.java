package com.github.MarcusDev01.ms.restaurante.services;

import com.github.MarcusDev01.ms.restaurante.dto.ReservaDTO;
import com.github.MarcusDev01.ms.restaurante.entities.Reserva;
import com.github.MarcusDev01.ms.restaurante.entities.Restaurante;
import com.github.MarcusDev01.ms.restaurante.exceptions.DatabaseException;
import com.github.MarcusDev01.ms.restaurante.exceptions.ResourceNotFoundException;
import com.github.MarcusDev01.ms.restaurante.repositories.ReservaRepository;
import com.github.MarcusDev01.ms.restaurante.repositories.RestauranteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<ReservaDTO> findAllreserva(){
        return reservaRepository.findAll().stream().map(ReservaDTO::new).toList();

    }

    @Transactional(readOnly = true)
    public ReservaDTO findReservaById(Long id){
        Reserva reserva = reservaRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Recurso nao encontrado. ID:"+ id)
        );

        return new ReservaDTO(reserva);
    }

    @Transactional
    public ReservaDTO saveReserva(ReservaDTO inputDTO){
        Reserva reserva = new Reserva();
        copyDtoToReserva(inputDTO, reserva);
        reserva = reservaRepository.save(reserva);
        return new ReservaDTO(reserva);
    }

    public ReservaDTO updateReserva(Long id, ReservaDTO inputDTO){
         try {
            Reserva reserva =  reservaRepository.getReferenceById(id);
            copyDtoToReserva(inputDTO, reserva);
            reserva = reservaRepository.save(reserva);
            return new ReservaDTO(reserva);
         }catch (EntityNotFoundException e){
                throw  new ResourceNotFoundException("recurso nao encontrado.ID: "+ id);
         }
    }
    @Transactional (propagation = Propagation.SUPPORTS)
    public void deleteReservaById(Long id){
        if (!reservaRepository.existsById(id)){
            throw new ResourceNotFoundException("recurso nao encontrado. ID: "+id);
        }

        try{
            reservaRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("nao foi possivel excluir a reserva");
        }
    }

    private void copyDtoToReserva(ReservaDTO inputDTO, Reserva reserva) {
        reserva.setData(inputDTO.getData());
        reserva.setNomeCliente(inputDTO.getNomeCliente());
        reserva.setQtdPessoas(inputDTO.getQtdPessoas());

        Restaurante restaurante = restauranteRepository.findById(inputDTO.getRestauranteId())
                .orElseThrow(()->new ResourceNotFoundException("Restaurante nao encontrado"));
        reserva.setRestaurante(restaurante);
    }
}
