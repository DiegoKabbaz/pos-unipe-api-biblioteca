package com.pos.biblioteca.api_biblioteca.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList; // Importe ArrayList
import java.util.HashSet;   // Importe HashSet
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String titulo;
    private String descricao;
    private Integer qtdePaginas;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "livro_autor",
        joinColumns = @JoinColumn(name = "livro_id"),
        inverseJoinColumns = @JoinColumn(name = "autor_id"))
    private Set<Autor> autores = new HashSet<>(); // <-- ALTERE AQUI

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "livro_id")
    private List<ExemplarLivro> exemplares = new ArrayList<>(); // <-- E AQUI
}
