package com.surgiflow.backend.models.salaCirurgia;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum TipoCirurgia {
    GERAL,
    CARDIACA,
    ORTOPEDICA,
    HIBRIDA;
}
