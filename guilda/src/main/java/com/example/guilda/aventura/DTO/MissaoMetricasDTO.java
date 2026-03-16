package com.example.guilda.aventura.DTO;

import com.example.guilda.aventura.model.NivelPerigo;
import com.example.guilda.aventura.model.StatusMissao;

import java.math.BigDecimal;

public record MissaoMetricasDTO(
        String titulo,
        StatusMissao status,
        NivelPerigo perigo,
        long qtdParticipantes,
        BigDecimal totalRecompensas
) {}