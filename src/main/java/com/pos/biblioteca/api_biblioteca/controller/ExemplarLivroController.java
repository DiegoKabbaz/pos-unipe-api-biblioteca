package com.pos.biblioteca.api_biblioteca.controller;

import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroResponseDto;
import com.pos.biblioteca.api_biblioteca.service.ExemplarLivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExemplarLivroController {

    private final ExemplarLivroService exemplarService;

    
    @PostMapping("/exemplares")
    public ResponseEntity<ExemplarLivroResponseDto> criarExemplar(@RequestBody ExemplarLivroRequestDto exemplarDto) {
        return ResponseEntity.status(201).body(exemplarService.criarExemplar(exemplarDto));
    }

    
    @GetMapping("/livros/{livroId}/exemplares")
    public ResponseEntity<List<ExemplarLivroResponseDto>> listarExemplaresPorLivro(@PathVariable UUID livroId) {
        return ResponseEntity.ok(exemplarService.listarExemplaresPorLivro(livroId));
    }

    
    @DeleteMapping("/exemplares/{id}")
    public ResponseEntity<Void> removerExemplar(@PathVariable UUID id) {
        exemplarService.removerExemplar(id);
        return ResponseEntity.noContent().build();
    }
}
