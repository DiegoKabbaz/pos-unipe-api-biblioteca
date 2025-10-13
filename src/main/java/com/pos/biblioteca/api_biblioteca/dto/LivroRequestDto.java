package com.pos.biblioteca.api_biblioteca.dto;

import java.util.Set;
import java.util.UUID;

public class LivroRequestDto {

    private String titulo;
    private String descricao;
    private Integer qtdePaginas;
    private Set<UUID> autoresIds;

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQtdePaginas() {
        return qtdePaginas;
    }

    public void setQtdePaginas(Integer qtdePaginas) {
        this.qtdePaginas = qtdePaginas;
    }

    public Set<UUID> getAutoresIds() {
        return autoresIds;
    }

    public void setAutoresIds(Set<UUID> autoresIds) {
        this.autoresIds = autoresIds;
    }
}