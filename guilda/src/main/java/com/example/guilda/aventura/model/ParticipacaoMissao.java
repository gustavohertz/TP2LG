package com.example.guilda.aventura.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "participacoes_missao", schema = "aventura")
@Getter
@Setter
public class ParticipacaoMissao {

    @EmbeddedId
    private ParticipacaoId id = new ParticipacaoId();

    @ManyToOne
    @MapsId("missaoId")
    @JoinColumn(name = "missao_id")
    private Missao missao;

    @ManyToOne
    @MapsId("aventureiroId")
    @JoinColumn(name = "aventureiro_id")
    private aventureiro.Aventureiro aventureiro;

    @Enumerated(EnumType.STRING)
    private PapelMissao papel;

    private BigDecimal recompensaOuro;
    private boolean destaqueMvp;

    @CreationTimestamp
    private LocalDateTime dataRegistro;
}
