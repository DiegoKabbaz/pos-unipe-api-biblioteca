package com.pos.biblioteca.api_biblioteca.service;

import com.pos.biblioteca.api_biblioteca.dto.EmprestimoRequestDto;
import com.pos.biblioteca.api_biblioteca.dto.EmprestimoResponseDto;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface EmprestimoService {
    EmprestimoResponseDto realizarEmprestimo(EmprestimoRequestDto emprestimoDto);
    List<EmprestimoResponseDto> listarTodos();
    EmprestimoResponseDto buscarPorId(UUID id);
    List<EmprestimoResponseDto> buscarPorIntervaloDeDatas(LocalDateTime inicio, LocalDateTime fim);
}