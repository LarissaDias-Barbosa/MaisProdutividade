# 📌 Objetivo do Projeto:

Esta API java, desenvolvi com foco de aprender a desenvolver um produto real. Como uma API que possa se integrar a um aplicativo, para ajudar nas tarefas diárias.
semelhante ao trello e notion. 

# 🚀 APRENDIZADO COM O PROJETO
Durante o desenvolvimento deste projeto, revisei e coloquei em prática, o pensamento lógico e computacional,
com regras de negócios claras e bem definidas, documentar erros de forma profissional. Definir as responsabilidades e atribuições de cada tabela no banco de dados.

# 🚀 TECNOLOGIAS UTILIZADAS:
- Java 21;
- Spring Boot;
- PostgreSQL;
- Maven;

COMO CLONAR O REPOSITÓRIO:
Primeiro, é preciso ter o java 17+ instalado na sua máquina, e o banco PostgreSQL; 
Em seguida, use o git:

git clone https://github.com/LarissaDias-Barbosa/MaisProdutividade.git

DEPOIS ENTRE NA PASTA:
cd MaisProdutividade;

CRIE UM BANCO NO POSTGRESQL: 
CREATE DATABASE nome_do_banco;

CONFIGURE O 'APPLICATION.PROPERTIES'
spring.datasource.url=jdbc:postgresql://localhost:5432/
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# Executando o Projeto
mvn spring-boot:run

# Ou gere o .jar
mvn clean package
java -jar target/nome-do-arquivo.jar




