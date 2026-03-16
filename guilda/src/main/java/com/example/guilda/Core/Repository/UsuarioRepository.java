package com.example.guilda.Core.Repository;


import com.example.guilda.Core.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Consulta customizada para carregar tudo de uma vez (evita o problema N+1)
    @Query("SELECT u FROM Usuario u JOIN FETCH u.roles r JOIN FETCH r.permissions WHERE u.id = :id")
    Optional<Usuario> findByIdWithRolesAndPermissions(Long id);
}