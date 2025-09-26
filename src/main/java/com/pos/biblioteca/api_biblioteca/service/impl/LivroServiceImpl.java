package com.pos.biblioteca.api_biblioteca.service.impl;


import com.pos.biblioteca.api_biblioteca.dto.AutorDto;
import com.pos.biblioteca.api_biblioteca.dto.ContagemExemplaresDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroResponseDto;
import com.pos.biblioteca.api_biblioteca.entity.Autor;
import com.pos.biblioteca.api_biblioteca.entity.Livro;
import com.pos.biblioteca.api_biblioteca.entity.enums.StatusLivro;
import com.pos.biblioteca.api_biblioteca.repository.AutorRepository;
import com.pos.biblioteca.api_biblioteca.repository.LivroRepository;
import com.pos.biblioteca.api_biblioteca.service.LivroService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LivroServiceImpl implements LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    @Override
    public LivroResponseDto criarLivro(LivroRequestDto livroDto) {
       
        if (livroDto.autoresIds() == null || livroDto.autoresIds().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pelo menos um ID de autor é necessário.");
        }

        Set<Autor> autores = new HashSet<>(autorRepository.findAllById(livroDto.autoresIds()));
        
        
        if (autores.size() != livroDto.autoresIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Um ou mais IDs de autor fornecidos não existem.");
        }

        Livro livro = new Livro();
        livro.setTitulo(livroDto.titulo());
        livro.setDescricao(livroDto.descricao());
        livro.setQtdePaginas(livroDto.qtdePaginas());
        livro.setAutores(autores);

        Livro livroSalvo = livroRepository.save(livro);
        return mapearParaResponseDto(livroSalvo);
    }

    @Override
    public List<LivroResponseDto> listarLivros(String titulo) {
        List<Livro> livros;
        if (titulo == null || titulo.isBlank()) {
            livros = livroRepository.findAll();
        } else {
            livros = livroRepository.findByTituloContainingIgnoreCase(titulo);
        }
        return livros.stream().map(this::mapearParaResponseDto).collect(Collectors.toList());
    }

    @Override
    public LivroResponseDto obterLivroPorId(UUID id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));
        return mapearParaResponseDto(livro);
    }

    @Override
    public LivroResponseDto alterarLivro(UUID id, LivroRequestDto livroDto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));
        
       
        if (livroDto.autoresIds() == null || livroDto.autoresIds().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pelo menos um ID de autor é necessário.");
        }

        Set<Autor> autores = new HashSet<>(autorRepository.findAllById(livroDto.autoresIds()));

        if (autores.size() != livroDto.autoresIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Um ou mais IDs de autor fornecidos não existem.");
        }
        
        livro.setTitulo(livroDto.titulo());
        livro.setDescricao(livroDto.descricao());
        livro.setQtdePaginas(livroDto.qtdePaginas());
        livro.setAutores(autores);

        Livro livroSalvo = livroRepository.save(livro);
        return mapearParaResponseDto(livroSalvo);
    }

    @Override
    public void removerLivro(UUID id) {
        if (!livroRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado");
        }
        livroRepository.deleteById(id);
    }

    @Override
    public ContagemExemplaresDto contarExemplaresPorLivro(UUID livroId) {
        Livro livro = livroRepository.findById(livroId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));

        long total = livro.getExemplares() != null ? livro.getExemplares().size() : 0;
        long disponiveis = total > 0 ? livro.getExemplares().stream().filter(e -> e.getStatusLivro() == StatusLivro.DISPONIVEL).count() : 0;
        long emprestados = total > 0 ? livro.getExemplares().stream().filter(e -> e.getStatusLivro() == StatusLivro.EMPRESTADO).count() : 0;
        long reservados = total > 0 ? livro.getExemplares().stream().filter(e -> e.getStatusLivro() == StatusLivro.RESERVADO).count() : 0;

        return new ContagemExemplaresDto(total, disponiveis, emprestados, reservados);
    }

    private LivroResponseDto mapearParaResponseDto(Livro livro) {
        Set<AutorDto> autoresDto = livro.getAutores().stream()
                .map(autor -> new AutorDto(autor.getId(), autor.getNome()))
                .collect(Collectors.toSet());
        return new LivroResponseDto(livro.getId(), livro.getTitulo(), livro.getDescricao(), livro.getQtdePaginas(), autoresDto);
    }
}
