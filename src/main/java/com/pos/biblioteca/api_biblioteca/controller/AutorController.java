package com.pos.biblioteca.api_biblioteca.controller;

import com.pos.biblioteca.api_biblioteca.dto.AutorDto;
import com.pos.biblioteca.api_biblioteca.dto.AutorRequestDto;
import com.pos.biblioteca.api_biblioteca.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/autores") // Endereço base para todos os endpoints de autor
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;

    @PostMapping
    public ResponseEntity<AutorDto> criarAutor(@RequestBody AutorRequestDto autorRequestDto) {
        return ResponseEntity.status(201).body(autorService.criarAutor(autorRequestDto));
    }

    @GetMapping
    public ResponseEntity<List<AutorDto>> listarAutores() {
        return ResponseEntity.ok(autorService.listarAutores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDto> obterAutorPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(autorService.obterAutorPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerAutor(@PathVariable UUID id) {
        autorService.removerAutor(id);
        return ResponseEntity.noContent().build();
    }
}
