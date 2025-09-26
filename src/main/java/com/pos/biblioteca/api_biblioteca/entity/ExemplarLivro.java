    package com.pos.biblioteca.api_biblioteca.entity;

    import com.pos.biblioteca.api_biblioteca.entity.enums.StatusConservacao;
    import com.pos.biblioteca.api_biblioteca.entity.enums.StatusLivro;
    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;
    import java.util.UUID;

    @Entity
    @Getter
    @Setter
    @NoArgsConstructor
    public class ExemplarLivro {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private UUID id;

        @Enumerated(EnumType.STRING)
        private StatusLivro statusLivro;

        @Enumerated(EnumType.STRING)
        private StatusConservacao statusConservacao;

        // ADICIONE ESTA RELAÇÃO
        // Isto cria a ligação entre o Exemplar e o Livro no banco de dados.
        @ManyToOne
        @JoinColumn(name = "livro_id")
        private Livro livro;
    }
    
