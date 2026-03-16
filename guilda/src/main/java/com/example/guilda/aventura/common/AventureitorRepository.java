package com.example.guilda.aventura.common;

import com.example.guilda.aventura.model.ClasseAventureiro;
import com.example.guilda.aventura.model.aventureiro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AventureiroRepository extends JpaRepository<aventureiro.Aventureiro, Long> {

    @Query("SELECT a FROM Aventureiro a WHERE " +
            "(:status IS NULL OR a.ativo = :status) AND " +
            "(:classe IS NULL OR a.classe = :classe) AND " +
            "(:nivelMin IS NULL OR a.nivel >= :nivelMin) AND " +
            "(:nome IS NULL OR LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%')))")
    Page<aventureiro.Aventureiro> findWithFilters(Boolean status, ClasseAventureiro classe, Integer nivelMin, String nome, Pageable pageable);

    @Query("SELECT new com.example.guilda.aventura.dto.AventureiroPerfilDTO(" +
            "a, c, " +
            "(SELECT COUNT(p) FROM ParticipacaoMissao p WHERE p.aventureiro = a), " +
            "(SELECT m.titulo FROM ParticipacaoMissao pm JOIN pm.missao m WHERE pm.aventureiro = a ORDER BY m.dataCriacao DESC LIMIT 1)) " +
            "FROM Aventureiro a LEFT JOIN a.companheiro c WHERE a.id = :id")
    Optional<AventureiroPerfilDTO> findPerfilById(Long id);
}
