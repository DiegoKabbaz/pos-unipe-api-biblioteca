package com.pos.biblioteca.api_biblioteca.controller;

import com.pos.biblioteca.api_biblioteca.dto.EmprestimoRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.EmprestimoResponseDto;
import com.pos.biblioteca.api_biblioteca.service.EmprestimoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping
    public ResponseEntity<EmprestimoResponseDto> realizarEmprestimo(@RequestBody EmprestimoRequestDto requestDto) {
        EmprestimoResponseDto novoEmprestimo = emprestimoService.realizarEmprestimo(requestDto);
        return new ResponseEntity<>(novoEmprestimo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmprestimoResponseDto>> listarEmprestimos() {
        return ResponseEntity.ok(emprestimoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponseDto> buscarEmprestimoPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(emprestimoService.buscarPorId(id));
    }

    // Endpoint para atender ao requisito de busca por intervalo de dataHoraEmprestimo 
    @GetMapping("/buscar-por-data")
    public ResponseEntity<List<EmprestimoResponseDto>> buscarPorIntervaloDeDatas(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {
        
        List<EmprestimoResponseDto> emprestimos = emprestimoService.buscarPorIntervaloDeDatas(inicio, fim);
        return ResponseEntity.ok(emprestimos);
    }
}