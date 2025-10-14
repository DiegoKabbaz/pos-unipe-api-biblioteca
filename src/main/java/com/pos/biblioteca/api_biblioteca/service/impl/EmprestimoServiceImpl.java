package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.*;
import com.pos.biblioteca.api_biblioteca.entity.*;
import com.pos.biblioteca.api_biblioteca.enums.StatusEmprestimo;
import com.pos.biblioteca.api_biblioteca.enums.StatusLivro;
import com.pos.biblioteca.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.pos.biblioteca.api_biblioteca.exception.RegraDeNegocioException;
import com.pos.biblioteca.api_biblioteca.repository.*;
import com.pos.biblioteca.api_biblioteca.service.EmprestimoService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EmprestimoServiceImpl implements EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioBibliotecaRepository usuarioRepository;
    private final ExemplarLivroRepository exemplarLivroRepository;

    public EmprestimoServiceImpl(EmprestimoRepository emprestimoRepository,
                                 UsuarioBibliotecaRepository usuarioRepository,
                                 ExemplarLivroRepository exemplarLivroRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.exemplarLivroRepository = exemplarLivroRepository;
    }

    @Override
    @Transactional
    public EmprestimoResponseDto realizarEmprestimo(EmprestimoRequestDto emprestimoDto) {
        UsuarioBiblioteca usuario = usuarioRepository.findById(emprestimoDto.getUsuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com ID " + emprestimoDto.getUsuarioId() + " não encontrado."));

        List<ExemplarLivro> exemplares = exemplarLivroRepository.findAllById(emprestimoDto.getExemplaresIds());

        if (exemplares.size() != emprestimoDto.getExemplaresIds().size()) {
            throw new RecursoNaoEncontradoException("Um ou mais exemplares com os IDs fornecidos não foram encontrados.");
        }

        for (ExemplarLivro exemplar : exemplares) {
            if (exemplar.getStatusLivro() != StatusLivro.DISPONIVEL) {
                throw new RegraDeNegocioException("O exemplar com ID " + exemplar.getId() + " não está disponível para empréstimo.");
            }
        }
        
        exemplares.forEach(exemplar -> exemplar.setStatusLivro(StatusLivro.EMPRESTADO));
        exemplarLivroRepository.saveAll(exemplares);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setUsuario(usuario);
        emprestimo.setExemplares( exemplares);
        emprestimo.setDataHoraEmprestimo(LocalDateTime.now());
        emprestimo.setStatusEmprestimo(StatusEmprestimo.ATIVO);

        emprestimo = emprestimoRepository.save(emprestimo);

        return toResponseDto(emprestimo);
    }

    @Override
    public List<EmprestimoResponseDto> listarTodos() {
        return emprestimoRepository.findAll().stream().map(this::toResponseDto).collect(Collectors.toList());
    }

    @Override
    public EmprestimoResponseDto buscarPorId(UUID id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo com ID " + id + " não encontrado."));
        return toResponseDto(emprestimo);
    }

    @Override
    public List<EmprestimoResponseDto> buscarPorIntervaloDeDatas(LocalDateTime inicio, LocalDateTime fim) {
        return emprestimoRepository.findByDataHoraEmprestimoBetween(inicio, fim).stream()
                .map(this::toResponseDto).collect(Collectors.toList());
    }

    private EmprestimoResponseDto toResponseDto(Emprestimo emprestimo) {
        EmprestimoResponseDto dto = new EmprestimoResponseDto();
        BeanUtils.copyProperties(emprestimo, dto);

        UsuarioResponseDto usuarioDto = new UsuarioResponseDto();
        BeanUtils.copyProperties(emprestimo.getUsuario(), usuarioDto);
        dto.setUsuario(usuarioDto);

        List<ExemplarLivroResponseDto> exemplaresDto = emprestimo.getExemplares().stream().map(exemplar -> {
            ExemplarLivroResponseDto exemplarDto = new ExemplarLivroResponseDto();
            BeanUtils.copyProperties(exemplar, exemplarDto);
            if (exemplar.getLivro() != null) {
                exemplarDto.setLivroId(exemplar.getLivro().getId());
            }
            return exemplarDto;
        }).collect(Collectors.toList());
        dto.setExemplares(exemplaresDto);

        return dto;
    }
}