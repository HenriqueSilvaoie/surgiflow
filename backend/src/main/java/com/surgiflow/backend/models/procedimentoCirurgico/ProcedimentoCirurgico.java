package com.surgiflow.backend.models.procedimentoCirurgico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Table(name = "procedimentos_cirurgicos")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProcedimentoCirurgico {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String codigoTUSS;

    private String descricao;

    private int duracaoMediaMinutos;

    private String tipoSalaExigido;

    private List<String> equipamentosObrigatorios;

    @Column(name = "status")
    private StatusAgendamento statusAgendamento;
}
