package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.*;
import com.pos.biblioteca.api_biblioteca.entity.Autor;
import com.pos.biblioteca.api_biblioteca.entity.ExemplarLivro;
import com.pos.biblioteca.api_biblioteca.entity.Livro;
import com.pos.biblioteca.api_biblioteca.exception.RecursoNaoEncontradoException;
import com.pos.biblioteca.api_biblioteca.repository.AutorRepository;
import com.pos.biblioteca.api_biblioteca.repository.ExemplarLivroRepository;
import com.pos.biblioteca.api_biblioteca.repository.LivroRepository;
import com.pos.biblioteca.api_biblioteca.service.LivroService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LivroServiceImpl implements LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final ExemplarLivroRepository exemplarLivroRepository; // Adicionado para corrigir o erro

    public LivroServiceImpl(LivroRepository livroRepository, AutorRepository autorRepository, ExemplarLivroRepository exemplarLivroRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.exemplarLivroRepository = exemplarLivroRepository; // Adicionado para corrigir o erro
    }

    @Override
    public LivroResponseDto criarLivro(LivroRequestDto livroDto) {
        Set<Autor> autores = new HashSet<>(autorRepository.findAllById(livroDto.getAutoresIds()));
        if (autores.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pelo menos um autor válido é necessário.");
        }
        Livro livro = new Livro();
        livro.setTitulo(livroDto.getTitulo());
        livro.setDescricao(livroDto.getDescricao());
        livro.setQtdePaginas(livroDto.getQtdePaginas());
        livro.setAutores(autores);
        Livro livroSalvo = livroRepository.save(livro);
        return mapearParaResponseDto(livroSalvo);
    }

    @Override
    public List<LivroResponseDto> getTodosOsLivros() {
        return livroRepository.findAll().stream()
                .map(this::mapearParaResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public LivroResponseDto getLivroPorId(UUID id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro com ID " + id + " não encontrado."));
        return mapearParaResponseDto(livro);
    }

    @Override
    public LivroResponseDto atualizarLivro(UUID id, LivroRequestDto livroDto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro com ID " + id + " não encontrado para atualização."));
        Set<Autor> autores = new HashSet<>(autorRepository.findAllById(livroDto.getAutoresIds()));
        if (autores.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pelo menos um autor válido é necessário.");
        }
        livro.setTitulo(livroDto.getTitulo());
        livro.setDescricao(livroDto.getDescricao());
        livro.setQtdePaginas(livroDto.getQtdePaginas());
        livro.setAutores(autores);
        Livro livroAtualizado = livroRepository.save(livro);
        return mapearParaResponseDto(livroAtualizado);
    }

    @Override
    public void removerLivro(UUID id) {
        livroRepository.deleteById(id);
    }

    @Override
    public ContagemExemplaresDto contarExemplaresPorLivro(UUID livroId) {
        // CORREÇÃO APLICADA AQUI
        List<ExemplarLivro> exemplares = exemplarLivroRepository.findByLivroId(livroId);

        long total = exemplares.size();
        long disponiveis = exemplares.stream().filter(e -> e.getStatusLivro() == com.pos.biblioteca.api_biblioteca.enums.StatusLivro.DISPONIVEL).count();
        long emprestados = exemplares.stream().filter(e -> e.getStatusLivro() == com.pos.biblioteca.api_biblioteca.enums.StatusLivro.EMPRESTADO).count();
        long reservados = exemplares.stream().filter(e -> e.getStatusLivro() == com.pos.biblioteca.api_biblioteca.enums.StatusLivro.RESERVADO).count();

        return new ContagemExemplaresDto(total, disponiveis, emprestados, reservados);
    }

    private LivroResponseDto mapearParaResponseDto(Livro livro) {
        Set<AutorDto> autoresDto = livro.getAutores().stream()
                .map(autor -> new AutorDto(autor.getId(), autor.getNome()))
                .collect(Collectors.toSet());
        return new LivroResponseDto(livro.getId(), livro.getTitulo(), livro.getDescricao(), livro.getQtdePaginas(), autoresDto);
    }
}