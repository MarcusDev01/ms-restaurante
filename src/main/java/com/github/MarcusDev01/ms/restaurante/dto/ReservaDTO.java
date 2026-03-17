package com.github.MarcusDev01.ms.restaurante.dto;


import com.github.MarcusDev01.ms.restaurante.entities.Reserva;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ReservaDTO {

    private Long id;

    @FutureOrPresent(message = "a data da reserva nao pode ser antes de hoje")
    private LocalDate data;

    @NotBlank(message = "o campo nomeCliente é obrigatório")
    @Size(min = 3, max = 100, message = "o nome deve ter entre 3 a 100 caracteres")
    private String nomeCliente;

    @NotNull(message = "numero de pessoas é obrigatorio")
    @Positive( message = "Numero de pessoas deve ser maior q 0 ")
    private int qtdPessoas;

    private Long restauranteId;


    public ReservaDTO(Reserva reserva) {
        id = reserva.getId();
        data = reserva.getData();
        nomeCliente = reserva.getNomeCliente();
        qtdPessoas = reserva.getQtdPessoas();
        restauranteId = reserva.getRestaurante().getId();

    }
}
