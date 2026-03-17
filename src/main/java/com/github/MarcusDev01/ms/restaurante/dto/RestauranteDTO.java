package com.github.MarcusDev01.ms.restaurante.dto;


import com.github.MarcusDev01.ms.restaurante.entities.Restaurante;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RestauranteDTO {
    private Long id;

    @NotBlank(message = "o campo nome é obrigatório")
    @Size(min = 5, max = 120, message = "o nome deve ter entre 5 a 120 caracteres")
    private String nome;

    @NotBlank(message = "o campo endereco é obrigatório")
    @Size(min = 5, max = 120, message = "o endereco deve ter entre 5 a 120 caracteres")
    private String endereco;

    @NotBlank(message = "o campo cidade é obrigatório")
    @Size(min = 3, max = 100, message = "a cidade deve ter entre 3 a 100 caracteres")
    private String cidade;

    @NotBlank(message = "o campo uf é obrigatório")

    private String uf;

    private List<ReservaDTO> reserva;

    public RestauranteDTO(Restaurante restaurante) {
        id = restaurante.getId();
        nome = restaurante.getNome();
        endereco = restaurante.getEndereco();
        cidade = restaurante.getCidade();
        uf = restaurante.getUf();

        reserva = restaurante.getReservas().stream().map(ReservaDTO :: new).toList();
    }
}
