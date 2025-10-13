package com.pos.biblioteca.api_biblioteca.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.pos.biblioteca.api_biblioteca.enums.StatusEmprestimo;

@Entity
@Table(name = "emprestimos")
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime dataHoraEmprestimo;

    private LocalDateTime dataHoraDevolucao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEmprestimo statusEmprestimo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_biblioteca_id", nullable = false)
    private UsuarioBiblioteca usuario;

    @OneToMany
    @JoinColumn(name = "emprestimo_id")
    private List<ExemplarLivro> exemplares;
    
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public LocalDateTime getDataHoraEmprestimo() { return dataHoraEmprestimo; }
    public void setDataHoraEmprestimo(LocalDateTime dataHoraEmprestimo) { this.dataHoraEmprestimo = dataHoraEmprestimo; }
    public LocalDateTime getDataHoraDevolucao() { return dataHoraDevolucao; }
    public void setDataHoraDevolucao(LocalDateTime dataHoraDevolucao) { this.dataHoraDevolucao = dataHoraDevolucao; }
    public StatusEmprestimo getStatusEmprestimo() { return statusEmprestimo; }
    public void setStatusEmprestimo(StatusEmprestimo statusEmprestimo) { this.statusEmprestimo = statusEmprestimo; }
    public UsuarioBiblioteca getUsuario() { return usuario; }
    public void setUsuario(UsuarioBiblioteca usuario) { this.usuario = usuario; }
    public List<ExemplarLivro> getExemplares() { return exemplares; }
    public void setExemplares(List<ExemplarLivro> exemplares) { this.exemplares = exemplares; }
}