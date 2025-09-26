package com.pos.biblioteca.api_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pos.biblioteca.api_biblioteca.entity.Livro;

import java.util.List;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
    List<Livro> findByTituloContainingIgnoreCase(String titulo);
}