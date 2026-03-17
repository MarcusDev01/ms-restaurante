package com.github.MarcusDev01.ms.restaurante.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    private String nomeCliente;

    private int qtdPessoas;

    @ManyToOne
    @JoinColumn (name = "restaurante_id" , nullable = false)
    private Restaurante restaurante;

}
