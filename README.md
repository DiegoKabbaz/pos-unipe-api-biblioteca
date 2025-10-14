API de Biblioteca (api-biblioteca)
API RESTful para o gerenciamento de um sistema de biblioteca, permitindo o cadastro de livros, autores, usuários e a gestão de empréstimos.

Este projeto foi desenvolvido como parte da Pós-Graduação em Desenvolvimento Web Full Stack na disciplina de Programação Back-End II.

🚀 Tecnologias Utilizadas
Java 17

Spring Boot (v3.3.4)

Spring Data JPA (Hibernate)

Banco de Dados H2 (Em memória)

Maven (Gerenciador de dependências)

Lombok (Para redução de código boilerplate)

Springdoc-openapi (Swagger) (Para documentação da API)

SLF4J & Logback (Para sistema de logs)

✨ Funcionalidades Implementadas
O projeto atende a todos os requisitos funcionais solicitados:

[✔] Operações de CRUD (Cadastrar, Remover, Alterar e Listar) para Autores e Livros.

[✔] Operações de CRUD para UsuarioBiblioteca.

[✔] Gestão de Emprestimo (Cadastro e Listagem).

[✔] Busca de empréstimos por intervalo de data (dataHoraEmprestimo) via query string.

[✔] Regra de negócio para permitir o empréstimo apenas de exemplares com status DISPONIVEL.

[✔] Tratamento de exceções centralizado utilizando @ControllerAdvice.

[✔] Documentação de todos os controllers e endpoints com Swagger (Springdoc).

[✔] Sistema de logs de erro que salva as falhas em um arquivo (logs/error.log) utilizando SLF4J e Logback.

🏃‍♂️ Como Executar o Projeto Localmente
Clone o repositório:

Bash

git clone [COLE A URL DO SEU REPOSITÓRIO NO GITHUB AQUI]
Navegue até a pasta do projeto:

Bash

cd api-biblioteca
Compile e construa o projeto com o Maven:
(Isso irá baixar todas as dependências)

Bash

mvn clean install
Execute a aplicação:

Bash

mvn spring-boot:run
(Ou execute a classe ApiBibliotecaApplication.java diretamente na sua IDE)

A aplicação estará rodando em http://localhost:8080.

📚 Documentação da API (Endpoints)
Após iniciar a aplicação, a documentação completa da API, gerada pelo Swagger, estará disponível interativamente no seu navegador.

Acesse a URL abaixo para visualizar e testar todos os endpoints:

http://localhost:8080/swagger-ui/index.html
