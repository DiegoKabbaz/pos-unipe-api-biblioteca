package com.pos.biblioteca.api_biblioteca.controller;


import com.pos.biblioteca.api_biblioteca.dto.ContagemExemplaresDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.LivroResponseDto;
import com.pos.biblioteca.api_biblioteca.service.LivroService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @PostMapping
    public ResponseEntity<LivroResponseDto> criarLivro(@RequestBody LivroRequestDto livroDto) {
        return ResponseEntity.status(201).body(livroService.criarLivro(livroDto));
    }

    @GetMapping
    public ResponseEntity<List<LivroResponseDto>> listarLivros(@RequestParam(required = false) String titulo) {
        return ResponseEntity.ok(livroService.listarLivros(titulo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDto> obterLivroPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(livroService.obterLivroPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroResponseDto> alterarLivro(@PathVariable UUID id, @RequestBody LivroRequestDto livroDto) {
        return ResponseEntity.ok(livroService.alterarLivro(id, livroDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerLivro(@PathVariable UUID id) {
        livroService.removerLivro(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{livroId}/exemplares/contagem")
    public ResponseEntity<ContagemExemplaresDto> contarExemplares(@PathVariable UUID livroId) {
        return ResponseEntity.ok(livroService.contarExemplaresPorLivro(livroId));
    }
}