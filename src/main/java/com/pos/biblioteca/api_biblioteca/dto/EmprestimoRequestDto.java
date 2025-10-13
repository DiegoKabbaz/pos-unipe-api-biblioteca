package com.pos.biblioteca.api_biblioteca.dto;

import java.util.List;
import java.util.UUID;

public class EmprestimoRequestDto {

    private UUID usuarioId;
    private List<UUID> exemplaresIds;

    // Getters e Setters
    public UUID getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(UUID usuarioId) {
        this.usuarioId = usuarioId;
    }

    public List<UUID> getExemplaresIds() {
        return exemplaresIds;
    }

    public void setExemplaresIds(List<UUID> exemplaresIds) {
        this.exemplaresIds = exemplaresIds;
    }
}