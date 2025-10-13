package com.pos.biblioteca.api_biblioteca.entity;

import com.pos.biblioteca.api_biblioteca.enums.StatusConservacao;
import com.pos.biblioteca.api_biblioteca.enums.StatusLivro;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "exemplares_livro")
public class ExemplarLivro {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusConservacao statusConservacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusLivro statusLivro;

    // Getters e Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public Livro getLivro() { return livro; }
    public void setLivro(Livro livro) { this.livro = livro; }
    public StatusConservacao getStatusConservacao() { return statusConservacao; }
    public void setStatusConservacao(StatusConservacao statusConservacao) { this.statusConservacao = statusConservacao; }
    public StatusLivro getStatusLivro() { return statusLivro; }
    public void setStatusLivro(StatusLivro statusLivro) { this.statusLivro = statusLivro; }
}