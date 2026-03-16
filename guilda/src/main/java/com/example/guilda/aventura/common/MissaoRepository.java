package com.example.guilda.aventura.common;

import com.example.guilda.aventura.model.Missao;
import com.example.guilda.aventura.model.NivelPerigo;
import com.example.guilda.aventura.model.StatusMissao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface MissaoRepository extends JpaRepository<Missao, Long> {

    @Query("SELECT m FROM Missao m WHERE " +
            "(:status IS NULL OR m.status = :status) AND " +
            "(:perigo IS NULL OR m.nivelPerigo = :perigo) AND " +
            "(:inicio IS NULL OR m.dataCriacao >= :inicio) AND " +
            "(:fim IS NULL OR m.dataCriacao <= :fim)")
    Page<Missao> findMissõesComFiltros(StatusMissao status, NivelPerigo perigo, LocalDateTime inicio, LocalDateTime fim, Pageable pageable);
}
