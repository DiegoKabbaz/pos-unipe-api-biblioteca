package com.pos.biblioteca.api_biblioteca.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class EmprestimoRequestDto {
    private UUID usuarioId;
    private List<UUID> exemplaresIds;
}