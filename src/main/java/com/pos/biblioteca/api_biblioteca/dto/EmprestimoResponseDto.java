package com.pos.biblioteca.api_biblioteca.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.pos.biblioteca.api_biblioteca.enums.StatusEmprestimo;

public class EmprestimoResponseDto {
    private UUID id;
    private LocalDateTime dataHoraEmprestimo;
    private LocalDateTime dataHoraDevolucao;
    private StatusEmprestimo statusEmprestimo;
    private UsuarioResponseDto usuario;
    private List<ExemplarLivroResponseDto> exemplares;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public LocalDateTime getDataHoraEmprestimo() { return dataHoraEmprestimo; }
    public void setDataHoraEmprestimo(LocalDateTime dataHoraEmprestimo) { this.dataHoraEmprestimo = dataHoraEmprestimo; }
    public LocalDateTime getDataHoraDevolucao() { return dataHoraDevolucao; }
    public void setDataHoraDevolucao(LocalDateTime dataHoraDevolucao) { this.dataHoraDevolucao = dataHoraDevolucao; }
    public StatusEmprestimo getStatusEmprestimo() { return statusEmprestimo; }
    public void setStatusEmprestimo(StatusEmprestimo statusEmprestimo) { this.statusEmprestimo = statusEmprestimo; }
    public UsuarioResponseDto getUsuario() { return usuario; }
    public void setUsuario(UsuarioResponseDto usuario) { this.usuario = usuario; }
    public List<ExemplarLivroResponseDto> getExemplares() { return exemplares; }
    public void setExemplares(List<ExemplarLivroResponseDto> exemplares) { this.exemplares = exemplares; }
}