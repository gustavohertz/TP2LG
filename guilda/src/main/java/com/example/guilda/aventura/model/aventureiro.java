package com.example.guilda.aventura.model;

import com.example.guilda.Core.Model.Organizacao;
import com.example.guilda.Core.Model.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDateTime;

public class aventureiro {
    @Entity
    @Table(name = "aventureiros", schema = "aventura")
    @Getter
    @Setter
    public class Aventureiro {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(optional = false)
        @JoinColumn(name = "organizacao_id")
        private Organizacao organizacao;

        @ManyToOne(optional = false)
        @JoinColumn(name = "usuario_cadastro_id")
        private Usuario usuarioCadastro;

        @Column(length = 120, nullable = false)
        private String nome;

        @Enumerated(EnumType.STRING)
        private ClasseAventureiro classe;

        @Min(1)
        private int nivel;

        private boolean ativo = true;

        @CreationTimestamp
        private LocalDateTime dataCriacao;

        @UpdateTimestamp
        private LocalDateTime dataAtualizacao;

        @OneToOne(mappedBy = "aventureiro", cascade = CascadeType.ALL, orphanRemoval = true)
        private Companheiro companheiro;
    }

    @Entity
    @Table(name = "companheiros", schema = "aventura")
    @Getter
    @Setter
    public class Companheiro {
        @Id
        private Long id;

        @OneToOne
        @MapsId
        @JoinColumn(name = "aventureiro_id")
        private Aventureiro aventureiro;

        @Column(length = 120, nullable = false)
        private String nome;

        @Enumerated(EnumType.STRING)
        private EspecieCompanheiro especie;

        @Range(min = 0, max = 100)
        private int lealdade;

    }
}
