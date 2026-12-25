package com.surgiflow.backend.models.alocacaoEquipamento;

import com.surgiflow.backend.models.agendamentoCirurgico.AgendamentoCirurgico;
import com.surgiflow.backend.models.equipamentoMedico.EquipamentoMedico;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "alocacao_equipamentos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AlocacaoEquipamento {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "equipamento_id", nullable = false)
    private EquipamentoMedico equipamentoMedico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "agendamento_id", nullable = false)
    private AgendamentoCirurgico agendamentoCirurgico;

    private int quantidadeReservada;
}
