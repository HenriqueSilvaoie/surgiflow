package com.surgiflow.backend.models.equipamentoMedico;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum CategoriaEquipamento {
    IMAGEM,
    ANESTESIA,
    MONITORAMENTO,
    VIDEO;
}
