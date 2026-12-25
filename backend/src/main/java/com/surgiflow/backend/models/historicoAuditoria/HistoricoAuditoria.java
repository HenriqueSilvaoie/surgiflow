package com.surgiflow.backend.models.historicoAuditoria;

import com.surgiflow.backend.models.agendamentoCirurgico.AgendamentoCirurgico;
import com.surgiflow.backend.models.procedimentoCirurgico.StatusAgendamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import javax.xml.crypto.Data;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "historicos_auditorias")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HistoricoAuditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "agendamento_id", nullable = false)
    private AgendamentoCirurgico agendamentoCirurgico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private String acao;

    @Enumerated(EnumType.STRING)
    private StatusAgendamento statusAnterior;

    @Enumerated(EnumType.STRING)
    private StatusAgendamento statusNovo;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload_alteracoes", columnDefinition = "jsonb")
    private String payloadAlteracoes;

    private OffsetDateTime dataHoraEvento;

    private String ipOrigem;
}
