package com.example.guilda.aventura.model;

import com.example.guilda.Core.Model.Organizacao;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "missoes", schema = "aventura")
@Getter @Setter
public class Missao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @Column(length = 150, nullable = false)
    private String titulo;

    @Enumerated(EnumType.STRING)
    private NivelPerigo nivelPerigo;

    @Enumerated(EnumType.STRING)
    private StatusMissao status;

    @CreationTimestamp
    private LocalDateTime dataCriacao;

    private LocalDateTime dataInicio;
    private LocalDateTime dataTermino;
}



