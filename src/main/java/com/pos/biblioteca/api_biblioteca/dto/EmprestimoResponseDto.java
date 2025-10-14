package com.pos.biblioteca.api_biblioteca.dto;

import com.pos.biblioteca.api_biblioteca.enums.StatusEmprestimo;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class EmprestimoResponseDto {
    private UUID id;
    private LocalDateTime dataHoraEmprestimo;
    private LocalDateTime dataHoraDevolucao;
    private StatusEmprestimo statusEmprestimo;
    private UsuarioResponseDto usuario;
    private List<ExemplarLivroResponseDto> exemplares;
}