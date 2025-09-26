package com.pos.biblioteca.api_biblioteca.repository;

import com.pos.biblioteca.api_biblioteca.entity.ExemplarLivro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExemplarLivroRepository extends JpaRepository<ExemplarLivro, UUID> {

    
    List<ExemplarLivro> findByLivroId(UUID livroId);

}
