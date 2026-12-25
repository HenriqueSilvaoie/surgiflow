package com.surgiflow.backend.models.equipamentoMedico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Entity
@Table(name = "equipamentos_medicos")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EquipamentoMedico {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String codigoPatrimonio;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria")
    private CategoriaEquipamento categoriaEquipamento;

    private int quantidadeTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private EquipamentoStatus equipamentoStatus;
}
