package com.example.guilda.Core.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "organizacoes", schema = "audit")
@Getter
@Setter
public class Organizacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    private boolean ativo;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}