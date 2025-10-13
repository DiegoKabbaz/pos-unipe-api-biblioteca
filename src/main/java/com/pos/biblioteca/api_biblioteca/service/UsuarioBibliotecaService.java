package com.pos.biblioteca.api_biblioteca.service;

import com.pos.biblioteca.api_biblioteca.dto.UsuarioRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.UsuarioResponseDto;

import java.util.List;
import java.util.UUID;

public interface UsuarioBibliotecaService {

    UsuarioResponseDto salvar(UsuarioRequestDto usuarioDto);
    List<UsuarioResponseDto> listarTodos();
    UsuarioResponseDto buscarPorId(UUID id);
    UsuarioResponseDto atualizar(UUID id, UsuarioRequestDto usuarioDto);
    void deletar(UUID id);

}