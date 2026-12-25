package com.surgiflow.backend.models.salaCirurgia;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "salas_cirurgia")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SalaCirurgia {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String codigo;

    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_cirurgia")
    private TipoCirurgia tipoCirurgia;

    @Column(name = "tempo_higienizacao")
    private int tempoHigienizacaoMinutos;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_cirurgia")
    private StatusCirurgia statusCirurgia;
}
