package com.pos.biblioteca.api_biblioteca.entity;

import com.pos.biblioteca.api_biblioteca.enums.StatusConservacao;
import com.pos.biblioteca.api_biblioteca.enums.StatusLivro;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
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
}