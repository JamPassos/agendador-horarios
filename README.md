# Agendador de Horários

API REST desenvolvida em Java com Spring Boot para gerenciamento de agendamentos. O sistema permite criar, consultar, atualizar e deletar agendamentos de serviços, com validação de conflito de horários.


---

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.0.3
- Spring Data JPA
- Hibernate
- Banco de dados H2 (em memória)
- Lombok
- Postman (testes da API)
- Maven

---

## Arquitetura do projeto

```
src/main/java/com/agendadorhorarios/
├── controller/
│   └── AgendamentoController.java
├── infrastructure/
│   ├── entity/
│   │   └── Agendamento.java
│   └── repository/
│       └── AgendamentoRepository.java
└── services/
    └── AgendamentoService.java
```

---

## Funcionalidades

- Cadastrar um novo agendamento
- Listar agendamentos por dia
- Alterar um agendamento existente
- Deletar um agendamento
- Validação de conflito de horários, impede dois agendamentos no mesmo horário e serviço

---

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | /agendamentos | Cadastrar agendamento |
| GET | /agendamentos?data=YYYY-MM-DD | Buscar agendamentos por dia |
| PUT | /agendamentos | Alterar agendamento |
| DELETE | /agendamentos | Deletar agendamento |

---

## Exemplo de requisição

```json
{
    "servico": "Unhas",
    "profissional": "Manicure",
    "dataHoraAgendamento": "2026-03-03T10:00:00",
    "cliente": "Jamile",
    "telefoneCliente": "7199999999"
}
```

---

## Como executar

1. Clone o repositório
2. Abra o projeto em sua IDE de preferência
3. Execute a classe `AgendadorHorariosApplication`
4. Acesse `http://localhost:8080`

### Console do banco de dados H2

Com a aplicacao rodando, acesse `http://localhost:8080/h2-console` com as configuracoes:

- JDBC URL: `jdbc:h2:mem:agendamentos-db`
- Username: `sa`
- Password: (vazio)

---

## Testes

Os endpoints foram testados utilizando o Postman


