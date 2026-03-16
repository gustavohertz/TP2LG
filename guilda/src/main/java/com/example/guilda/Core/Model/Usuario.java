package com.example.guilda.Core.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.management.relation.Role;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuarios", schema = "audit", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"organizacao_id", "email"})
})
@Getter
@Setter
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacao_id", nullable = false)
    private Organizacao organizacao;

    private String nome;
    private String email;

    @Column(name = "senha_hash")
    private String senhaHash;

    private String status;

    @ManyToMany
    @JoinTable(
            name = "usuarios_roles", schema = "audit",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}