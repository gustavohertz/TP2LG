package com.example.guilda.aventura.DTO;

import java.math.BigDecimal;

public record RankingAventureiroDTO(
        Long id,
        String nome,
        long totalParticipacoes,
        BigDecimal totalOuro,
        long totalDestaques
) {}
