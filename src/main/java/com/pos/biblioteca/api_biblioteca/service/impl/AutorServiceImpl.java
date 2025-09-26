package com.pos.biblioteca.api_biblioteca.service.impl;

import com.pos.biblioteca.api_biblioteca.dto.AutorDto;
import com.pos.biblioteca.api_biblioteca.dto.AutorRequestDto;
import com.pos.biblioteca.api_biblioteca.entity.Autor;
import com.pos.biblioteca.api_biblioteca.repository.AutorRepository;
import com.pos.biblioteca.api_biblioteca.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AutorServiceImpl implements AutorService {

    private final AutorRepository autorRepository;

    @Override
    public AutorDto criarAutor(AutorRequestDto autorRequestDto) {
        if (autorRequestDto.nome() == null || autorRequestDto.nome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O nome do autor não pode ser vazio.");
        }

        Autor autor = new Autor();
        autor.setNome(autorRequestDto.nome());
        
        Autor autorSalvo = autorRepository.save(autor);
        return new AutorDto(autorSalvo.getId(), autorSalvo.getNome());
    }

    @Override
    public List<AutorDto> listarAutores() {
        return autorRepository.findAll().stream()
                .map(autor -> new AutorDto(autor.getId(), autor.getNome()))
                .collect(Collectors.toList());
    }

    @Override
    public AutorDto obterAutorPorId(UUID id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));
        return new AutorDto(autor.getId(), autor.getNome());
    }

    @Override
    public void removerAutor(UUID id) {
        if (!autorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado");
        }
        autorRepository.deleteById(id);
    }
}
