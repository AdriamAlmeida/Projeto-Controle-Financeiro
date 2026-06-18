# 💰 Controle Financeiro

Aplicação de controle financeiro pessoal em Java, executada em terminal. O código principal está em `ProjetoFinal/demo` e o projeto é construído com Maven.

## 👥 Colaboradores

- [Adriam Almeida](https://github.com/AdriamAlmeida)
- [Daniel Trindade](https://github.com/TrindadeDaniel)

---

## 📋 Funcionalidades implementadas

- 🔐 Login por email e senha
- 👤 Cadastro de usuário com nome, email, senha e data de cadastro
- 💸 Registro de rendas do tipo:
  - Salário Fixo
  - Bônus
  - Desconto
- 🧾 Registro de despesas com periodicidade:
  - Diária
  - Semanal
  - Mensal
  - Anual
- 📄 Listagem de rendas e despesas do usuário logado
- 📊 Relatório de saldo com indicação de situação positiva ou negativa
- 🔄 Redefinição de senha após 3 tentativas incorretas, usando histórico de últimas 3 senhas

---

## 🛠️ Tecnologias utilizadas

- Java 17
- Maven
- MySQL Connector/J 9.7.0
- MySQL local

---

## 📁 Estrutura do projeto

- `ProjetoFinal/demo/pom.xml` — projeto Maven
- `ProjetoFinal/demo/src/main/java/com/example/Main.java` — ponto de entrada da aplicação
- `ProjetoFinal/demo/src/main/java/com/example/controller/` — controle de menus e operações do usuário
- `ProjetoFinal/demo/src/main/java/com/example/model/` — entidades de domínio e classes de renda/desconto
- `ProjetoFinal/demo/src/main/java/com/example/model/dao/` — classes de acesso a dados (DAO)

---

## ⚠️ Configuração do banco de dados

A conexão com o banco MySQL é hardcoded em `ProjetoFinal/demo/src/main/java/com/example/model/dao/ConnectionFactory.java`:

- host: `localhost`
- database: `sistema`
- user: `root`
- password: `1234`

> Para usar outras credenciais, atualize `ConnectionFactory` ou configure seu MySQL para esses valores.

### Tabelas esperadas

O projeto utiliza as seguintes tabelas no banco `sistema`:

- `usuarios`
  - `id` INT AUTO_INCREMENT PRIMARY KEY
  - `nome` VARCHAR
  - `email` VARCHAR
  - `senha` VARCHAR
  - `dataCadastro` VARCHAR

- `historico_senhas`
  - `id` INT AUTO_INCREMENT PRIMARY KEY
  - `idUsuario` INT
  - `senha` VARCHAR
  - `dataAlteracao` DATETIME

- `rendas`
  - `id` INT AUTO_INCREMENT PRIMARY KEY
  - `tipo` VARCHAR
  - `descricao` VARCHAR
  - `valor` DOUBLE
  - `data` VARCHAR
  - `idUsuario` INT
  - `mesReferencia` INT
  - `anoReferencia` INT
  - `motivo` VARCHAR

- `despesas`
  - `id` INT AUTO_INCREMENT PRIMARY KEY
  - `tipo` VARCHAR
  - `descricao` VARCHAR
  - `valor` DOUBLE
  - `dataRegistro` VARCHAR
  - `periodicidade` VARCHAR
  - `idUsuario` INT

> Observação: não há script SQL incluído no repositório. Crie manualmente o banco e as tabelas antes de executar.

---

## ⚙️ Pré-requisitos

- Java JDK 17
- Maven
- MySQL funcionando localmente

---

## 🚀 Como executar

1. Abra o terminal em `ProjetoFinal/demo`:

```bash
cd ProjetoFinal/demo
```

2. Compile o projeto:

```bash
mvn clean compile
```

3. Execute a aplicação (via IDE ou Maven):

```bash
mvn exec:java -Dexec.mainClass=com.example.Main
```

> Alternativamente, rode `Main` diretamente na IDE se preferir.

---

## 🧭 Uso da aplicação

1. Escolha `2 - Cadastrar novo usuario` para criar um usuário.
2. Escolha `1 - Fazer Login` para entrar com email e senha.
3. No menu principal, use:
   - `1` para cadastrar renda
   - `2` para cadastrar despesa
   - `3` para listar rendas
   - `4` para listar despesas
   - `5` para ver relatório de saldo
   - `0` para sair/logoff

4. Se a senha for errada 3 vezes, o sistema exige criar nova senha.

---

## 📌 Observações importantes

- A senha é salva em texto simples no banco.
- Não há configuração externa para o banco; os dados estão codificados em `ConnectionFactory`.
- O app é um sistema de console; não há interface web.
