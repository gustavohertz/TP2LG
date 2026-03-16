package com.example.guilda.aventura.common;

import com.example.guilda.aventura.DTO.RankingAventureiroDTO;
import com.example.guilda.aventura.model.ParticipacaoId;
import com.example.guilda.aventura.model.ParticipacaoMissao;
import com.example.guilda.aventura.model.StatusMissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface ParticipacaoRepository extends JpaRepository<ParticipacaoMissao, ParticipacaoId> {

    @Query("SELECT new com.example.guilda.aventura.dto.RankingAventureiroDTO(" +
            "a.id, a.nome, COUNT(p), SUM(p.recompensaOuro), COUNT(CASE WHEN p.destaqueMvp = true THEN 1 END)) " +
            "FROM ParticipacaoMissao p JOIN p.aventureiro a JOIN p.missao m " +
            "WHERE (:inicio IS NULL OR m.dataCriacao >= :inicio) " +
            "AND (:status IS NULL OR m.status = :status) " +
            "GROUP BY a.id, a.nome ORDER BY COUNT(p) DESC")
    List<RankingAventureiroDTO> obterRanking(LocalDateTime inicio, StatusMissao status);
}