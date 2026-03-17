package com.github.MarcusDev01.ms.restaurante.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_restaurante")
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String nome;

    private String endereco;

    private String cidade;

    private  String uf;

    @OneToMany(mappedBy = "restaurante")
    private List<Reserva> reservas = new ArrayList<>();
}
