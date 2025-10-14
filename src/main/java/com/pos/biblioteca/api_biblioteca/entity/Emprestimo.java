package com.pos.biblioteca.api_biblioteca.entity;

import com.pos.biblioteca.api_biblioteca.enums.StatusEmprestimo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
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
}