
# ms-restaurante

Microsserviço em Java para gestão de pedidos de um restaurante, desenvolvido com Spring Boot como parte dos estudos de Programação Orientada a Objetos e arquitetura de microsserviços.

## 🚀 Tecnologias

- **Java 17**
- **Spring Boot 3.5.11**
- **Spring Data JPA** — persistência de dados
- **Spring Web** — construção da API REST
- **Spring Validation** — validação de dados de entrada
- **H2 Database** — banco de dados em memória para desenvolvimento/testes
- **Lombok** — redução de código boilerplate
- **Maven** — gerenciamento de dependências e build

## 📁 Estrutura do projeto

```
ms-restaurante/
├── src/
│   ├── main/
│   │   ├── java/           # Código-fonte da aplicação
│   │   └── resources/      # Configurações (application.properties/yml)
│   └── test/                # Testes automatizados
├── pom.xml                  # Configuração Maven e dependências
└── mvnw / mvnw.cmd          # Maven Wrapper
```

<!-- TODO: atualize esta seção com os pacotes reais do seu projeto,
     por exemplo: controller/, service/, repository/, model/ -->

## ⚙️ Como executar

Pré-requisitos: **Java 17** instalado.

```bash
# Clonar o repositório
git clone https://github.com/MarcusDev01/ms-restaurante.git
cd ms-restaurante

# Rodar com o Maven Wrapper (não precisa ter o Maven instalado)
./mvnw spring-boot:run
```

A aplicação sobe por padrão em `http://localhost:8080`.

## 🗄️ Banco de dados

O projeto usa H2 em memória para desenvolvimento — os dados são reiniciados a cada execução. O console do H2 pode ser acessado (se habilitado) em:

```
http://localhost:8080/h2-console
```

<!-- TODO: confirme a URL de conexão (JDBC URL) configurada em application.properties -->

## 📌 Funcionalidades

<!-- TODO: substitua pela lista real de endpoints/funcionalidades, exemplos: -->
- Cadastro e consulta de pedidos
- Gestão de itens do cardápio
- Atualização de status de pedidos (recebido, em preparo, pronto, entregue)

## 🧪 Testes

```bash
./mvnw test
```

## 👤 Autor

**Marcus Lucas**
Estudante de Sistemas de Informação — FIAP
[LinkedIn](https://www.linkedin.com/in/marcus-lucas-1979a2327/) · [GitHub](https://github.com/MarcusDev01)
