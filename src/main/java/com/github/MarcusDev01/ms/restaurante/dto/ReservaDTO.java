package com.github.MarcusDev01.ms.restaurante.dto;


import com.github.MarcusDev01.ms.restaurante.entities.Reserva;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ReservaDTO {

    private Long id;

    @NotBlank (message = "deve ser uma data atual ou futura")
    private LocalDate data;

    @NotBlank(message = "o campo nomeCliente é obrigatório")
    @Size(min = 3, max = 100, message = "o nome deve ter entre 3 a 100 caracteres")
    private String nomeCliente;

    @NotBlank(message = "numero de pessoas é obrigatorio")
    @Size(min = 1, message = "Numero de pessoas deve ser maior q 0 ")
    private int qtdPessoas;


    public ReservaDTO(Reserva reserva) {
        id = reserva.getId();
        data = reserva.getData();
        nomeCliente = reserva.getNomeCliente();
        qtdPessoas = reserva.getQtdPessoas();

    }
}
