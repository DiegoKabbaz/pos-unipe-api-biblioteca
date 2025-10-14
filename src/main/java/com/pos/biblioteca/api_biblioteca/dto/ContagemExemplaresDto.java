package com.pos.biblioteca.api_biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContagemExemplaresDto {
    private long total;
    private long disponiveis;
    private long emprestados;
    private long reservados;
}