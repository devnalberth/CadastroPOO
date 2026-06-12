# Cadastro POO

[Tecnologias](#-tecnologias) | [Projeto](#-projeto) | [Como executar](#-como-executar) | [Estrutura](#-estrutura-do-projeto) | [Licença](#-licença)

## 🚀 Tecnologias

Esse projeto foi desenvolvido com as seguintes tecnologias e conceitos:

- Java
- Programação Orientada a Objetos
- Herança
- Polimorfismo
- Encapsulamento
- `ArrayList`
- Serialização de objetos com `Serializable`
- Manipulação de arquivos binários com `ObjectInputStream` e `ObjectOutputStream`
- Aplicação em modo texto pelo terminal

## 💻 Projeto

O **Cadastro POO** é uma aplicação Java em modo console para cadastro de pessoas físicas e pessoas jurídicas.

O projeto foi desenvolvido com foco na prática dos principais conceitos de Programação Orientada a Objetos, utilizando classes de modelo, repositórios em memória e persistência de dados em arquivos binários.

A aplicação permite cadastrar dois tipos de pessoa:

- **Pessoa Física** — possui `id`, `nome`, `cpf` e `idade`
- **Pessoa Jurídica** — possui `id`, `nome` e `cnpj`

As classes `PessoaFisica` e `PessoaJuridica` herdam da classe base `Pessoa`, reutilizando os atributos e comportamentos comuns.

## ⚙️ Funcionalidades

O sistema possui um menu interativo com as seguintes opções:

- **Incluir Pessoa** — cadastra uma nova pessoa física ou jurídica
- **Alterar Pessoa** — atualiza os dados de uma pessoa já cadastrada
- **Excluir Pessoa** — remove uma pessoa pelo `id`
- **Buscar pelo Id** — consulta uma pessoa específica
- **Exibir Todos** — lista todos os registros cadastrados de um tipo
- **Persistir Dados** — salva os registros em arquivos binários
- **Recuperar Dados** — carrega os registros salvos anteriormente
- **Finalizar Programa** — encerra a aplicação

Além do menu interativo, o arquivo principal também executa um procedimento inicial de teste, criando alguns registros e validando a persistência dos repositórios.

## 🧱 Modelagem

Principais classes do projeto:

- `Pessoa` — classe base com `id`, `nome` e método `exibir`
- `PessoaFisica` — especialização de `Pessoa` com `cpf` e `idade`
- `PessoaJuridica` — especialização de `Pessoa` com `cnpj`
- `PessoaFisicaRepo` — repositório responsável por armazenar, alterar, excluir, buscar, persistir e recuperar pessoas físicas
- `PessoaJuridicaRepo` — repositório responsável por armazenar, alterar, excluir, buscar, persistir e recuperar pessoas jurídicas
- `CadastroPOO` — classe principal com execução dos testes e menu em modo texto

## ▶️ Como executar

Para executar o projeto, é necessário ter o **JDK** instalado na máquina.

### Opção 1 — Executar pelo VS Code

Abra a pasta do projeto no VS Code e execute a classe principal:

```text
src/CadastroPOO.java
```

Se estiver usando a extensão oficial de Java no VS Code, clique em **Run** acima do método `main`.

### Opção 2 — Executar pelo terminal

Na raiz do projeto, compile os arquivos Java:

```bash
javac -d out src/CadastroPOO.java src/model/*.java
```

Depois, execute a aplicação:

```bash
java -cp out CadastroPOO
```

## 💾 Persistência dos dados

Os dados são salvos em arquivos binários usando serialização de objetos.

Arquivos utilizados no projeto:

- `pessoas.fisica.bin`
- `pessoas.juridica.bin`

Durante o uso do menu, também é possível informar um prefixo personalizado para salvar e recuperar os arquivos:

```text
meusdados.fisica.bin
meusdados.juridica.bin
```

## 📁 Estrutura do projeto

```text
CadastroPOO/
├── src/
│   ├── CadastroPOO.java
│   └── model/
│       ├── Pessoa.java
│       ├── PessoaFisica.java
│       ├── PessoaFisicaRepo.java
│       ├── PessoaJuridica.java
│       └── PessoaJuridicaRepo.java
├── pessoas.fisica.bin
├── pessoas.juridica.bin
└── README.md
```

## 📝 Licença

Este projeto foi criado para fins de estudo.

---

Feito por **Nalberth Web**
