package com.surgiflow.backend.models.procedimentoCirurgico;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum StatusAgendamento {
    RASCUNHO,
    AGUARDANDO_APROVACAO,
    CONFIRMADA,
    REJEITADA,
    EM_ANDAMENTO,
    CANCELADA,
    CONCLUIDA;
}
