package com.pos.biblioteca.api_biblioteca.repository;

import com.pos.biblioteca.api_biblioteca.entity.UsuarioBiblioteca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface UsuarioBibliotecaRepository extends JpaRepository<UsuarioBiblioteca, UUID> {
}