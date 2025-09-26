package com.pos.biblioteca.api_biblioteca.service;

import com.pos.biblioteca.api_biblioteca.dto.AutorDto;
import com.pos.biblioteca.api_biblioteca.dto.AutorRequestDto;
import java.util.List;
import java.util.UUID;

// Interface que define o contrato para os serviços relacionados ao Autor.
public interface AutorService {

    // Cria um novo autor no sistema.
    AutorDto criarAutor(AutorRequestDto autorRequestDto);

    // Lista todos os autores cadastrados.
    List<AutorDto> listarAutores();

    // Busca um autor específico pelo seu ID.
    AutorDto obterAutorPorId(UUID id);

    // Remove um autor do sistema pelo seu ID.
    void removerAutor(UUID id);
}
