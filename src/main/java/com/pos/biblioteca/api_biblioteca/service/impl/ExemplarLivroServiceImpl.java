package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroResponseDto;
import com.pos.biblioteca.api_biblioteca.entity.ExemplarLivro;
import com.pos.biblioteca.api_biblioteca.entity.Livro;
import com.pos.biblioteca.api_biblioteca.entity.enums.StatusLivro;
import com.pos.biblioteca.api_biblioteca.repository.ExemplarLivroRepository;
import com.pos.biblioteca.api_biblioteca.repository.LivroRepository;
import com.pos.biblioteca.api_biblioteca.service.ExemplarLivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExemplarLivroServiceImpl implements ExemplarLivroService {

    private final ExemplarLivroRepository exemplarLivroRepository;
    private final LivroRepository livroRepository;

    @Override
    public ExemplarLivroResponseDto criarExemplar(ExemplarLivroRequestDto exemplarDto) {
        
        Livro livro = livroRepository.findById(exemplarDto.livroId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado para criar o exemplar."));

        
        ExemplarLivro exemplar = new ExemplarLivro();

        
        exemplar.setLivro(livro);

        
        exemplar.setStatusConservacao(exemplarDto.statusConservacao());
        
        
        exemplar.setStatusLivro(StatusLivro.DISPONIVEL);

        
        ExemplarLivro exemplarSalvo = exemplarLivroRepository.save(exemplar);

    
        return mapearParaResponseDto(exemplarSalvo);
    }

    @Override
    public List<ExemplarLivroResponseDto> listarExemplaresPorLivro(UUID livroId) {
        if (!livroRepository.existsById(livroId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado.");
        }
        return exemplarLivroRepository.findByLivroId(livroId).stream()
                .map(this::mapearParaResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void removerExemplar(UUID id) {
        if (!exemplarLivroRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Exemplar não encontrado.");
        }
        exemplarLivroRepository.deleteById(id);
    }

    
    private ExemplarLivroResponseDto mapearParaResponseDto(ExemplarLivro exemplar) {
        return new ExemplarLivroResponseDto(
                exemplar.getId(),
                exemplar.getStatusLivro(),
                exemplar.getStatusConservacao()
        );
    }
}

