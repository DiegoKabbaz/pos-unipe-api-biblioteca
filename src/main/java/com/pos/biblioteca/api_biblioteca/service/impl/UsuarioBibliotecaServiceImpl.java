package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.UsuarioRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.UsuarioResponseDto;
import com.pos.biblioteca.api_biblioteca.entity.UsuarioBiblioteca;
import com.pos.biblioteca.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.pos.biblioteca.api_biblioteca.repository.UsuarioBibliotecaRepository;
import com.pos.biblioteca.api_biblioteca.service.UsuarioBibliotecaService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UsuarioBibliotecaServiceImpl implements UsuarioBibliotecaService {

    private final UsuarioBibliotecaRepository usuarioRepository;

    public UsuarioBibliotecaServiceImpl(UsuarioBibliotecaRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponseDto salvar(UsuarioRequestDto usuarioDto) {
        UsuarioBiblioteca usuario = new UsuarioBiblioteca();
        BeanUtils.copyProperties(usuarioDto, usuario);
        usuario = usuarioRepository.save(usuario);
        return toResponseDto(usuario);
    }

    @Override
    public List<UsuarioResponseDto> listarTodos() {
        return usuarioRepository.findAll().stream().map(this::toResponseDto).collect(Collectors.toList());
    }

    @Override
    public UsuarioResponseDto buscarPorId(UUID id) {
        UsuarioBiblioteca usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com ID " + id + " não encontrado."));
        return toResponseDto(usuario);
    }

    @Override
    public UsuarioResponseDto atualizar(UUID id, UsuarioRequestDto usuarioDto) {
        UsuarioBiblioteca usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com ID " + id + " não encontrado para atualização."));
        
        BeanUtils.copyProperties(usuarioDto, usuario);
        usuario = usuarioRepository.save(usuario);
        return toResponseDto(usuario);
    }

    @Override
    public void deletar(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuário com ID " + id + " não encontrado para exclusão.");
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioResponseDto toResponseDto(UsuarioBiblioteca usuario) {
        UsuarioResponseDto dto = new UsuarioResponseDto();
        BeanUtils.copyProperties(usuario, dto);
        return dto;
    }
}