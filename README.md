📖 API REST para Gestão de Biblioteca
Sobre o Projeto
Este projeto é uma API REST completa para gerenciamento de uma biblioteca, desenvolvida como avaliação da disciplina de Programação Back-End II do curso de Pós-Graduação em Desenvolvimento Web Full Stack da UNIPÊ.

A API atende a todos os requisitos funcionais solicitados, permitindo operações de CRUD para Livros, Autores e seus respectivos Exemplares, além de funcionalidades de busca e contagem.

🚀 Tecnologias Utilizadas
Java 17: Versão da linguagem principal.

Spring Boot 3.3.4: Framework para construção da API.

Spring Data JPA: Camada de persistência de dados.

Maven: Gerenciador de dependências e build do projeto.

Banco de Dados H2: Banco de dados em memória, ideal para desenvolvimento e testes rápidos.

Lombok: Biblioteca para otimização de código boilerplate.

⚙️ Como Executar
Siga os passos abaixo para executar o projeto localmente.

Pré-requisitos
Java 17 (ou superior) instalado e configurado no JAVA_HOME.

Apache Maven instalado e configurado.

Passos para Execução
Clone o Repositório:

git clone [https://github.com/DiegoKabbaz/pos-unipe-api-biblioteca.git](https://github.com/DiegoKabbaz/pos-unipe-api-biblioteca.git)
cd api-biblioteca

Compile e Execute o Projeto:
No terminal, a partir da pasta raiz do projeto, execute o comando Maven:

./mvnw spring-boot:run

Acesso à API:
A aplicação estará disponível em http://localhost:8080.

Endpoints da API
A coleção completa de endpoints pode ser testada utilizando ferramentas como Postman ou Insomnia.

Autores (/api/autores)
POST /api/autores: Cria um novo autor.

GET /api/autores: Lista todos os autores.

DELETE /api/autores/{id}: Remove um autor por ID.

Livros (/api/livros)
POST /api/livros: Cria um novo livro.

GET /api/livros: Lista todos os livros.

GET /api/livros?titulo={nome}: Busca livros por parte do título (case-insensitive).

GET /api/livros/{id}: Obtém um livro por ID.

PUT /api/livros/{id}: Altera um livro por ID.

DELETE /api/livros/{id}: Remove um livro por ID.

GET /api/livros/{id}/exemplares/contagem: Retorna a contagem de exemplares de um livro.

Exemplares (/api/exemplares)
POST /api/exemplares: Adiciona um novo exemplar a um livro.

GET /api/exemplares/livro/{livroId}: Lista todos os exemplares de um livro específico.

DELETE /api/exemplares/{id}: Remove um exemplar por ID.
