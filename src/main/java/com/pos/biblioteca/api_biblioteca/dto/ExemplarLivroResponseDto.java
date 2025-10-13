package com.pos.biblioteca.api_biblioteca.dto;

import com.pos.biblioteca.api_biblioteca.enums.StatusConservacao;
import com.pos.biblioteca.api_biblioteca.enums.StatusLivro;
import java.util.UUID;

public class ExemplarLivroResponseDto {

    private UUID id;
    private UUID livroId;
    private StatusLivro statusLivro;
    private StatusConservacao statusConservacao;

    // Getters e Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getLivroId() {
        return livroId;
    }

    public void setLivroId(UUID livroId) {
        this.livroId = livroId;
    }

    public StatusLivro getStatusLivro() {
        return statusLivro;
    }

    public void setStatusLivro(StatusLivro statusLivro) {
        this.statusLivro = statusLivro;
    }

    public StatusConservacao getStatusConservacao() {
        return statusConservacao;
    }

    public void setStatusConservacao(StatusConservacao statusConservacao) {
        this.statusConservacao = statusConservacao;
    }
}