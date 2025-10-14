package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroResponseDto;
import com.pos.biblioteca.api_biblioteca.entity.ExemplarLivro;
import com.pos.biblioteca.api_biblioteca.entity.Livro;
import com.pos.biblioteca.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.pos.biblioteca.api_biblioteca.repository.ExemplarLivroRepository;
import com.pos.biblioteca.api_biblioteca.repository.LivroRepository;
import com.pos.biblioteca.api_biblioteca.service.ExemplarLivroService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ExemplarLivroServiceImpl implements ExemplarLivroService {

    private final ExemplarLivroRepository exemplarLivroRepository;
    private final LivroRepository livroRepository;

    public ExemplarLivroServiceImpl(ExemplarLivroRepository exemplarLivroRepository, LivroRepository livroRepository) {
        this.exemplarLivroRepository = exemplarLivroRepository;
        this.livroRepository = livroRepository;
    }

    @Override
    public ExemplarLivroResponseDto criarExemplar(ExemplarLivroRequestDto requestDto) {
        Livro livro = livroRepository.findById(requestDto.getLivroId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro com ID " + requestDto.getLivroId() + " não encontrado."));

        ExemplarLivro exemplar = new ExemplarLivro();
        BeanUtils.copyProperties(requestDto, exemplar);
        exemplar.setLivro(livro);

        ExemplarLivro exemplarSalvo = exemplarLivroRepository.save(exemplar);
        return toResponseDto(exemplarSalvo);
    }

    @Override
    public List<ExemplarLivroResponseDto> listarTodos() {
        return exemplarLivroRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ExemplarLivroResponseDto buscarPorId(UUID id) {
        ExemplarLivro exemplar = exemplarLivroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exemplar com ID " + id + " não encontrado."));
        return toResponseDto(exemplar);
    }

    @Override
    public void deletar(UUID id) {
        if (!exemplarLivroRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Exemplar com ID " + id + " não encontrado para exclusão.");
        }
        exemplarLivroRepository.deleteById(id);
    }

    private ExemplarLivroResponseDto toResponseDto(ExemplarLivro exemplar) {
        ExemplarLivroResponseDto responseDto = new ExemplarLivroResponseDto();
        BeanUtils.copyProperties(exemplar, responseDto);
        if (exemplar.getLivro() != null) {
            responseDto.setLivroId(exemplar.getLivro().getId());
        }
        return responseDto;
    }
}