package com.pos.biblioteca.api_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pos.biblioteca.api_biblioteca.entity.Autor;

import java.util.UUID;

public interface AutorRepository extends JpaRepository<Autor, UUID> {
}