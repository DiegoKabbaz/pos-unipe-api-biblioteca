package com.pos.biblioteca.api_biblioteca.controller;

import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.ExemplarLivroResponseDto;
import com.pos.biblioteca.api_biblioteca.service.ExemplarLivroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/exemplares")
public class ExemplarLivroController {

    private final ExemplarLivroService exemplarService;

    public ExemplarLivroController(ExemplarLivroService exemplarService) {
        this.exemplarService = exemplarService;
    }

    @PostMapping
    public ResponseEntity<ExemplarLivroResponseDto> criarExemplar(@RequestBody ExemplarLivroRequestDto requestDto) {
        return new ResponseEntity<>(exemplarService.criarExemplar(requestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExemplarLivroResponseDto>> listarTodos() {
        return ResponseEntity.ok(exemplarService.listarTodos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ExemplarLivroResponseDto> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(exemplarService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        exemplarService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}