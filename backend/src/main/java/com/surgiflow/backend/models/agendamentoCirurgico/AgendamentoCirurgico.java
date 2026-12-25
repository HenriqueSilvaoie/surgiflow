package com.surgiflow.backend.models.agendamentoCirurgico;

import com.surgiflow.backend.models.procedimentoCirurgico.ProcedimentoCirurgico;
import com.surgiflow.backend.models.procedimentoCirurgico.StatusAgendamento;
import com.surgiflow.backend.models.salaCirurgia.SalaCirurgia;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Table(name = "agendamentos_cirurgicos")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AgendamentoCirurgico {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String protocolo;

    private String pacienteNome;

    private String pacienteCPF;

    private int dataNascimento;

    private Usuario medicoResponsavel;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "nome_responsavel_id", nullable = false)
    private ProcedimentoCirurgico procedimento;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sala_id", nullable = false)
    private SalaCirurgia sala;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    private int dataHoraInicioPrevista;

    private int dataHoraFimPrevista;

    private int dataHoraInicioReal;

    private int dataHoraFimReal;

    @Column(name = "status")
    private StatusAgendamento statusAgendamento;

    private String observacoesClinicas;

    private String motivoCancelamentoOuRejeicao;
}
