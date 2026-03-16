package com.example.guilda.Core.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_entries", schema = "audit")
@Getter
@Setter
public class AuditEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @ManyToOne
    @JoinColumn(name = "actor_user_id")
    private Usuario actorUser; // Nullable conforme diagrama

    @Column(name = "action")
    private String action;

    @Column(name = "occurred_at")
    private LocalDateTime occurredAt;

    // Campos JSONB (Para PostgreSQL, requer configuração extra ou String)
    @Column(columnDefinition = "jsonb")
    private String diff;
}