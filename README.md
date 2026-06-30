# RPG Backend Java 21 + Spring Boot + MySQL

API REST criada para o banco `20261_prjint3_manha_lucascruz`, usando Java 21, Spring Boot, Spring Data JPA, MySQL Connector/J e Swagger/OpenAPI.

## Status lógico dos registros

O projeto usa o seguinte padrão em todas as tabelas:

- `1` = ativo
- `0` = inativo
- `-1` = apagado logicamente

O endpoint `DELETE` não remove o registro fisicamente do banco. Ele apenas altera o campo de status para `-1`.

## Como configurar o banco

Abra o arquivo:

```properties
src/main/resources/application.properties
```

Altere:

```properties
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

A URL já está configurada para:

```properties
jdbc:mysql://edumysql.acesso.rj.senac.br:3306/20261_prjint3_manha_lucascruz
```

## Como executar

```bash
mvn spring-boot:run
```

A aplicação sobe em:

```text
http://localhost:8080
```

## Swagger

Depois de iniciar o projeto, acesse:

```text
http://localhost:8080/swagger-ui.html
```

## Endpoints criados

### Usuários

```text
GET    /api/usuarios
GET    /api/usuarios/{id}
POST   /api/usuarios
PUT    /api/usuarios/{id}
PATCH  /api/usuarios/{id}/status/{status}
DELETE /api/usuarios/{id}
```

### Personagens

```text
GET    /api/personagens
GET    /api/personagens/{id}
POST   /api/personagens
PUT    /api/personagens/{id}
PATCH  /api/personagens/{id}/status/{status}
DELETE /api/personagens/{id}
```

### Habilidades

```text
GET    /api/habilidades
GET    /api/habilidades/{id}
POST   /api/habilidades
PUT    /api/habilidades/{id}
PATCH  /api/habilidades/{id}/status/{status}
DELETE /api/habilidades/{id}
```

### Ameaças

```text
GET    /api/ameacas
GET    /api/ameacas/{id}
POST   /api/ameacas
PUT    /api/ameacas/{id}
PATCH  /api/ameacas/{id}/status/{status}
DELETE /api/ameacas/{id}
```

### Regras

```text
GET    /api/regras
GET    /api/regras/{id}
POST   /api/regras
PUT    /api/regras/{id}
PATCH  /api/regras/{id}/status/{status}
DELETE /api/regras/{id}
```

## Exemplos de JSON

### Criar usuário

```json
{
  "status": 1,
  "nome": "Lucas Cruz",
  "email": "lucas@email.com",
  "senha": "123456"
}
```

### Criar personagem

```json
{
  "status": 1,
  "usuarioId": 1,
  "nome": "Arion",
  "classe": "Mago",
  "nivel": 1,
  "pontosVida": 100,
  "pontosMana": 80,
  "pontosSonho": 50,
  "sanidade": 90,
  "historia": "Personagem inicial."
}
```

### Criar habilidade

```json
{
  "status": 1,
  "personagemId": 1,
  "nome": "Luz Interior",
  "tipo": "Magia",
  "descricao": "Habilidade especial do personagem."
}
```

### Criar ameaça

```json
{
  "status": 1,
  "nome": "Sombra Antiga",
  "tipo": "Criatura",
  "nivel": 3,
  "vida": 150,
  "descricao": "Ameaça encontrada durante a jornada."
}
```

### Criar regra

```json
{
  "status": 1,
  "titulo": "Teste de sanidade",
  "descricao": "Regra para verificar perda ou recuperação de sanidade.",
  "categoria": "Sistema"
}
```
