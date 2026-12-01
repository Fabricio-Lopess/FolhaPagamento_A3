# 💰 Sistema de Folha de Pagamento

## 📌 Sobre o Projeto

O **Sistema de Folha de Pagamento** é uma aplicação desenvolvida em Java como trabalho acadêmico do curso de **Ciências da Computação**.

O objetivo do projeto é permitir o gerenciamento de colaboradores de uma empresa, oferecendo funcionalidades para cadastro, consulta, edição, exclusão e cálculo de salários de diferentes categorias profissionais.

A aplicação utiliza **Programação Orientada a Objetos (POO)** para representar os diferentes tipos de colaboradores e implementar suas respectivas regras de remuneração.

Além disso, utiliza o **PostgreSQL** para armazenar os dados de forma persistente, permitindo que os colaboradores cadastrados permaneçam disponíveis mesmo após o encerramento e a reinicialização do programa.

A interação com o sistema é realizada por meio de um menu no terminal.

---

## 🎯 Objetivos

- Desenvolver um sistema de gerenciamento de colaboradores.
- Implementar diferentes modalidades de remuneração.
- Automatizar o cálculo dos salários finais.
- Permitir o cadastro, a consulta, a edição e a exclusão de colaboradores.
- Gerar folhas de pagamento individuais e gerais.
- Apresentar um resumo financeiro dos salários por categoria.
- Implementar a persistência de dados utilizando PostgreSQL.
- Aplicar conceitos de Programação Orientada a Objetos.
- Desenvolver e executar testes automatizados para verificar o funcionamento do sistema.

---

## ⚙️ Funcionalidades

O sistema disponibiliza um menu interativo pelo terminal com as seguintes operações:

| Opção | Funcionalidade |
|---|---|
| 1 | Cadastrar colaborador padrão |
| 2 | Cadastrar colaborador comissionado |
| 3 | Cadastrar colaborador por produção |
| 4 | Gerar folha de pagamento |
| 5 | Exibir resumo da folha de pagamento |
| 6 | Listar colaboradores cadastrados |
| 7 | Editar ou excluir colaborador |
| 0 | Encerrar o programa |

### 👥 Categorias de Colaboradores

O sistema trabalha com três categorias de colaboradores.

#### 1. Colaborador Padrão

Possui os seguintes dados:

- Matrícula;
- Nome;
- Salário base.

O salário final corresponde ao próprio salário base.

**Fórmula:**

`Salário Final = Salário Base`

#### 2. Colaborador Comissionado

Possui os seguintes dados:

- Matrícula;
- Nome;
- Salário base;
- Valor das vendas;
- Percentual de comissão.

O salário final é calculado somando o salário base com a comissão obtida sobre as vendas realizadas.

**Fórmula:**

`Comissão = Valor das Vendas × (Percentual de Comissão / 100)`

`Salário Final = Salário Base + Comissão`

#### 3. Colaborador por Produção

Possui os seguintes dados:

- Matrícula;
- Nome;
- Salário base;
- Quantidade de peças produzidas;
- Valor pago por peça.

O salário final é calculado somando o salário base com o valor correspondente à produção realizada.

**Fórmula:**

`Adicional = Quantidade de Peças × Valor por Peça`

`Salário Final = Salário Base + Adicional`

### 💵 Geração da Folha de Pagamento

O sistema permite gerar dois tipos de folha:

**Folha individual:**
- Consulta um colaborador por meio de sua matrícula.
- Apresenta os dados cadastrais.
- Exibe o salário base e os valores adicionais.
- Apresenta o salário final calculado.

**Folha geral:**
- Apresenta os colaboradores cadastrados.
- Exibe suas respectivas matrículas, nomes e salários finais.
- Calcula o total geral da folha de pagamento.

### 📊 Resumo da Folha de Pagamento

O sistema também disponibiliza um resumo financeiro contendo:

- Total de salários dos colaboradores padrão.
- Total de salários dos colaboradores comissionados.
- Total de salários dos colaboradores por produção.
- Total geral da folha de pagamento.

### 📝 Gerenciamento de Colaboradores

O sistema oferece funcionalidades para manutenção dos cadastros:

- Consulta dos colaboradores cadastrados.
- Edição de matrícula.
- Edição de nome.
- Edição de salário base.
- Edição de informações específicas de cada categoria.
- Exclusão de colaboradores.

### 🔒 Validação de Dados

Durante os cadastros e as operações de manutenção, o sistema realiza validações para evitar informações inconsistentes.

Entre as validações implementadas estão:

- Matrícula positiva.
- Matrículas duplicadas.
- Nome não vazio.
- Salário base não negativo.
- Valor das vendas não negativo.
- Percentual de comissão não negativo.
- Quantidade de peças não negativa.
- Valor por peça não negativo.
- Verificação de entradas numéricas inválidas.

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 26 | Linguagem utilizada no desenvolvimento |
| PostgreSQL | Sistema de gerenciamento de banco de dados |
| JDBC | Comunicação entre Java e PostgreSQL |
| Maven | Gerenciamento de dependências e construção do projeto |
| JUnit 6 | Desenvolvimento e execução dos testes automatizados |
| Mockito | Biblioteca de apoio para testes |
| dotenv-java | Carregamento das configurações de ambiente |
| IntelliJ IDEA | Ambiente de desenvolvimento utilizado |

---

## 🧠 Conceitos de Programação Aplicados

Durante o desenvolvimento foram utilizados conceitos fundamentais da programação:

**Programação Orientada a Objetos (POO):** organização do sistema em classes e objetos, representando os colaboradores e suas características.

**Herança:** as classes específicas de colaboradores herdam atributos e comportamentos da classe principal `colaborador`.

**Polimorfismo:** utilização do método `calcularSalarioFinal()` com implementações específicas para cada categoria profissional.

**Encapsulamento:** utilização de atributos e métodos de acesso para controlar a manipulação das informações dos objetos.

**Sobrescrita de métodos (Override):** implementação de comportamentos específicos nas classes derivadas.

**Collections:** utilização de `ArrayList` para armazenar e manipular os colaboradores durante a execução.

**JDBC:** integração entre a aplicação Java e o banco de dados PostgreSQL.

**Tratamento de exceções:** utilização de mecanismos para tratar erros de entrada e exceções relacionadas ao banco de dados.

**Testes automatizados:** utilização do JUnit para verificar os cálculos salariais e o funcionamento das operações do sistema.

---

## 🗄️ Banco de Dados

O projeto utiliza o PostgreSQL para armazenar os dados dos colaboradores.

As informações são distribuídas em três tabelas, de acordo com a categoria profissional.

### Estrutura das tabelas

**Tabela: `colaborador`**

Armazena os colaboradores padrão.

| Campo | Tipo | Descrição |
|---|---|---|
| matricula | INTEGER | Matrícula do colaborador |
| salarioBase | NUMERIC | Salário base |
| nome | VARCHAR(100) | Nome do colaborador |

**Tabela: `colaborador_comissionado`**

Armazena os colaboradores que recebem comissão.

| Campo | Tipo | Descrição |
|---|---|---|
| matricula | INTEGER | Matrícula do colaborador |
| salarioBase | NUMERIC | Salário base |
| nome | VARCHAR(100) | Nome do colaborador |
| valor_vendas | NUMERIC | Valor total das vendas |
| percentual_comissao | NUMERIC | Percentual de comissão |

**Tabela: `colaborador_producao`**

Armazena os colaboradores remunerados por produção.

| Campo | Tipo | Descrição |
|---|---|---|
| matricula | INTEGER | Matrícula do colaborador |
| salarioBase | NUMERIC | Salário base |
| nome | VARCHAR(100) | Nome do colaborador |
| quantidade_pecas | INTEGER | Quantidade de peças produzidas |
| valor_por_peca | NUMERIC | Valor pago por peça |

### Persistência dos dados

Ao iniciar o programa, o sistema executa consultas nas três tabelas para recuperar os colaboradores cadastrados.

Durante as operações de cadastro, edição e exclusão, as alterações são realizadas no banco de dados e refletidas na lista utilizada pela aplicação.

Dessa maneira, os dados não dependem exclusivamente da memória do programa.

---

## 🔐 Configuração do Ambiente

Para estabelecer a conexão com o PostgreSQL, o projeto utiliza variáveis de ambiente carregadas pelo `dotenv-java`.

Na raiz do projeto, crie um arquivo chamado `.env` com as seguintes configurações:

```env
CHAVE_URL=jdbc:postgresql://localhost:5432/nome_do_banco
CHAVE_USER=seu_usuario
CHAVE_PASSWORD=sua_senha
```

Substitua os valores pelos dados correspondentes à sua instalação do PostgreSQL.

O projeto também disponibiliza o arquivo `.env.example`, que apresenta as variáveis necessárias para configurar a conexão.

**Importante:** o arquivo `.env` contém informações privadas de acesso ao banco de dados e não deve ser enviado ao GitHub. O projeto já possui uma regra no `.gitignore` para ignorá-lo.

---

## 📋 Pré-requisitos

Antes de executar o projeto, é necessário possuir:

- Java Development Kit (JDK) 26.
- Apache Maven.
- PostgreSQL instalado e em funcionamento.
- Um banco de dados PostgreSQL configurado.
- Uma IDE compatível com Java, como IntelliJ IDEA, Eclipse ou VS Code.

Também é necessário criar as três tabelas descritas na seção de banco de dados, respeitando os nomes e as colunas utilizadas pela aplicação.

---

## ▶️ Como Executar o Projeto

### 1. Clonar o repositório

```bash
git clone https://github.com/Fabricio-Lopess/FolhaPagamento_A3
```

Entre na pasta do projeto:

```bash
cd FolhaPagamento_A3
```

### 2. Configurar o banco de dados

Crie o banco de dados PostgreSQL e as três tabelas necessárias.

Configure o arquivo `.env` na raiz do projeto com os dados de conexão.

### 3. Carregar as dependências

Na raiz do projeto, execute:

```bash
mvn clean install
```

O Maven irá baixar as dependências e construir o projeto.

### 4. Executar pela IDE

1. Abra o projeto na sua IDE.
2. Aguarde o carregamento das dependências do Maven.
3. Localize `src/main/java/org/example/Main.java`.
4. Execute o método `main()`.
5. Utilize as opções apresentadas no terminal.

---

## 🧪 Testes Automatizados

O projeto possui testes automatizados desenvolvidos com JUnit 6.

Os testes estão organizados em dois arquivos principais:

### `ColaboradorTest.java`

Responsável por verificar os cálculos salariais das três categorias:

- Cálculo do salário final de um colaborador padrão.
- Cálculo do salário final de um colaborador comissionado.
- Cálculo do salário final de um colaborador por produção.

### `MainTest.java`

Responsável por verificar o funcionamento das operações do sistema, incluindo:

- Cadastro dos três tipos de colaboradores.
- Validação de nomes vazios.
- Validação de salários negativos.
- Validação de vendas e comissões negativas.
- Validação de quantidade de peças e valores por peça.
- Tratamento de entradas inválidas.
- Listagem dos colaboradores.
- Edição de cadastros.
- Exclusão de colaboradores.
- Geração de folha de pagamento individual.
- Geração de folha de pagamento geral.
- Exibição do resumo da folha de pagamento.
- Persistência dos dados após a reinicialização do programa.

### Executar os testes

Para executar os testes automatizados, utilize:

```bash
mvn test
```

**Observação:** os testes que realizam operações de cadastro, edição, exclusão ou recuperação de dados dependem de uma conexão válida com o PostgreSQL e de um banco configurado para testes.

---

## 📂 Estrutura do Projeto

```text
FolhaPagamento_A3/
│
├── .env.example
├── .gitignore
├── pom.xml
├── README.md
│
└── src/
    │
    ├── main/
    │   │
    │   └── java/
    │       │
    │       └── org/
    │           │
    │           └── example/
    │               │
    │               ├── Main.java
    │               ├── colaborador.java
    │               ├── ColaboradorPadrao.java
    │               ├── ColaboradorComissionado.java
    │               ├── ColaboradorProducao.java
    │               │
    │               └── connection/
    │                   └── DataBaseConnection.java
    │
    └── test/
        │
        └── java/
            │
            ├── ColaboradorTest.java
            └── MainTest.java
```

### 📄 Descrição dos Arquivos

| Arquivo | Responsabilidade |
|---|---|
| `Main.java` | Contém o menu principal e as operações de gerenciamento dos colaboradores. |
| `colaborador.java` | Classe base que representa os atributos e comportamentos comuns dos colaboradores. |
| `ColaboradorPadrao.java` | Representa o colaborador remunerado exclusivamente pelo salário base. |
| `ColaboradorComissionado.java` | Implementa o cálculo salarial com base em vendas e comissão. |
| `ColaboradorProducao.java` | Implementa o cálculo salarial com base na quantidade de peças produzidas. |
| `DataBaseConnection.java` | Responsável por estabelecer e disponibilizar a conexão com o PostgreSQL. |
| `ColaboradorTest.java` | Contém testes dos cálculos salariais das classes de colaboradores. |
| `MainTest.java` | Contém testes das funcionalidades e operações da aplicação. |
| `pom.xml` | Gerencia as dependências e configurações de construção do projeto. |
| `.env.example` | Apresenta as variáveis necessárias para configurar a conexão com o banco de dados. |

---

## 📌 Considerações Finais

O desenvolvimento deste projeto possibilitou a aplicação prática de conceitos de programação Java, orientação a objetos, manipulação de dados e integração com bancos de dados relacionais.

A implementação de diferentes categorias de colaboradores permitiu trabalhar com herança e polimorfismo, enquanto a utilização do PostgreSQL possibilitou a persistência das informações.

Além disso, a implementação de testes automatizados contribuiu para verificar o comportamento das funcionalidades e aumentar a confiabilidade do sistema.

---

## 🎓 Contexto Acadêmico

Projeto desenvolvido como trabalho acadêmico do curso de **Ciências da Computação**, com o objetivo de aplicar conhecimentos de programação, orientação a objetos, banco de dados e testes de software na construção de uma aplicação funcional.

---

**Projeto acadêmico — Sistema de Folha de Pagamento**

Desenvolvido em Java com PostgreSQL.
