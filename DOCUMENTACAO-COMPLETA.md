# 📚 Documentação Completa - Sistema de Gestão Escolar

## 📋 Índice
1. [Visão Geral do Sistema](#visão-geral-do-sistema)
2. [Arquitetura e Estrutura](#arquitetura-e-estrutura)
3. [Padrões de Projeto Implementados](#padrões-de-projeto-implementados)
4. [Localização dos Arquivos](#localização-dos-arquivos)
5. [Funcionalidades do Sistema](#funcionalidades-do-sistema)
6. [Testes Sugeridos](#testes-sugeridos)
7. [Tecnologias Utilizadas](#tecnologias-utilizadas)

---

## 🎯 Visão Geral do Sistema

O **Sistema de Gestão Escolar** é uma aplicação Java desenvolvida para gerenciar informações acadêmicas de uma instituição de ensino. O sistema permite o controle de:

- 👥 **Pessoas**: Alunos, Professores e Funcionários
- 📖 **Acadêmico**: Disciplinas, Turmas, Avaliações e Boletins
- 💰 **Financeiro**: Mensalidades
- 🏠 **Dados Complementares**: Endereços

### Níveis de Acesso
O sistema possui 3 níveis hierárquicos de usuários:
1. **ADMIN** (Administrador/Funcionário): Acesso completo
2. **PROFESSOR**: Acesso a funcionalidades acadêmicas
3. **ALUNO**: Acesso limitado a consultas pessoais

---

## 🏗️ Arquitetura e Estrutura

### Organização de Pacotes

```
br.com.sistemaescola/
├── Main.java                    # Classe principal com menus
├── DAO/                         # Camada de Acesso a Dados
│   ├── DAO.java                 # Interface genérica
│   ├── AlunoDAO.java           # CRUD de Alunos
│   ├── ProfessorDAO.java       # CRUD de Professores
│   ├── FuncionarioDAO.java     # CRUD de Funcionários
│   ├── DisciplinaDAO.java      # CRUD de Disciplinas
│   ├── TurmaDAO.java           # CRUD de Turmas
│   ├── MensalidadeDAO.java     # CRUD de Mensalidades
│   └── AvaliacaoDAO.java       # CRUD de Avaliações
├── Factory/                     # Padrão Factory
│   ├── PessoaFactory.java      # Cria pessoas
│   ├── AcademicoFactory.java   # Cria objetos acadêmicos
│   └── EnderecoFactory.java    # Cria endereços
├── Model/                       # Modelos/Entidades
│   ├── Pessoa.java             # Classe base
│   ├── Aluno.java
│   ├── Professor.java
│   ├── Funcionario.java
│   ├── Disciplina.java
│   ├── Turma.java
│   ├── Avaliacao.java
│   ├── Boletim.java
│   ├── Mensalidade.java
│   ├── Endereco.java
│   └── ... (outros)
└── util/
    └── JPAUtil.java            # Gerenciador JPA
```

---

## 🎨 Padrões de Projeto Implementados

### 1. 🔒 PADRÃO SINGLETON

#### O que é?
**Singleton** é um padrão que garante que uma classe tenha **apenas uma única instância** durante toda a execução do programa, fornecendo um ponto global de acesso a ela.

#### Por que usar?
Imagine que você tem uma **biblioteca** na escola. Não faz sentido ter várias bibliotecas iguais, certo? Você quer que todos usem **a mesma biblioteca**. O Singleton funciona assim: garante que só exista UMA instância da classe.

#### Benefícios:
- ✅ **Economia de memória**: Não cria múltiplas cópias do mesmo objeto
- ✅ **Controle centralizado**: Todos acessam a mesma instância
- ✅ **Consistência de dados**: Evita conflitos de informação
- ✅ **Performance**: Reutiliza a instância existente

#### Como está implementado?

**Localização dos Singletons:**
Todos os DAOs (Data Access Objects) utilizam o padrão Singleton:

📁 **src/main/java/br/com/sistemaescola/DAO/**
- `AlunoDAO.java` - **linha 119-130**
- `ProfessorDAO.java` - **linha 121-132**
- `FuncionarioDAO.java` - **linha 140-151**
- `DisciplinaDAO.java` - **linha 121-132**
- `TurmaDAO.java` - **linha 121-132**
- `MensalidadeDAO.java` - **linha 119-130**
- `AvaliacaoDAO.java` - **linha 125-136**

#### Exemplo de Código (AlunoDAO):

```java
public class AlunoDAO implements DAO<Aluno> {
    
    // 1. ATRIBUTO ESTÁTICO PRIVADO
    // Guarda a única instância da classe
    private static AlunoDAO instance;
    
    // 2. CONSTRUTOR PRIVADO (implícito)
    // Ninguém pode criar um "new AlunoDAO()" de fora
    
    // 3. MÉTODO PÚBLICO ESTÁTICO
    // A ÚNICA forma de obter a instância
    public static synchronized AlunoDAO getInstance() {
        if (instance == null) {           // Se ainda não existe
            instance = new AlunoDAO();    // Cria pela primeira vez
        }
        return instance;                  // Retorna sempre a mesma
    }
    
    // ... métodos de CRUD ...
}
```

#### Explicação Passo a Passo:

**1. Atributo estático privado:**
```java
private static AlunoDAO instance;
```
- `private`: Ninguém de fora pode acessar diretamente
- `static`: Pertence à classe, não a objetos individuais
- Armazena a única instância que será criada

**2. Método getInstance():**
```java
public static synchronized AlunoDAO getInstance()
```
- `public`: Qualquer um pode chamar
- `static`: Não precisa de objeto para chamar (AlunoDAO.getInstance())
- `synchronized`: Seguro para múltiplas threads (evita criar duas instâncias ao mesmo tempo)

**3. Lógica Lazy Initialization (Inicialização Preguiçosa):**
```java
if (instance == null) {
    instance = new AlunoDAO();
}
return instance;
```
- Só cria a instância quando alguém pede pela primeira vez
- Nas próximas chamadas, retorna a mesma instância já criada

#### Como é usado no Main.java:

```java
// DAOs (Singleton Pattern) - linha 21-27
private static AlunoDAO alunoDAO = AlunoDAO.getInstance();
private static ProfessorDAO professorDAO = ProfessorDAO.getInstance();
private static FuncionarioDAO funcionarioDAO = FuncionarioDAO.getInstance();
private static DisciplinaDAO disciplinaDAO = DisciplinaDAO.getInstance();
private static TurmaDAO turmaDAO = TurmaDAO.getInstance();
private static MensalidadeDAO mensalidadeDAO = MensalidadeDAO.getInstance();
```

**Todos** chamam `.getInstance()` e recebem **a mesma instância compartilhada**.

#### Analogia do Mundo Real:
Pense no Singleton como o **Diretor da Escola**:
- Existe apenas **UM** diretor
- Todos os professores, alunos e funcionários se comunicam com o **mesmo diretor**
- Não faz sentido ter vários diretores fazendo coisas diferentes
- Sempre que você precisa falar com o diretor, você acessa **aquele mesmo diretor único**

---

### 2. 🏭 PADRÃO FACTORY (Fábrica)

#### O que é?
**Factory** é um padrão que centraliza a criação de objetos complexos, escondendo os detalhes de construção e facilitando o processo.

#### Por que usar?
Imagine uma **fábrica de carros**. Em vez de você ter que montar peça por peça (motor, rodas, portas), você pede à fábrica "quero um carro modelo X" e ela entrega pronto. O Factory funciona assim para objetos.

#### Benefícios:
- ✅ **Centralização**: Um único lugar cria os objetos
- ✅ **Simplicidade**: Esconde a complexidade de construção
- ✅ **Manutenção**: Se mudar a forma de criar, muda em um só lugar
- ✅ **Código limpo**: Menos repetição, mais legível

#### Localização das Factories:

📁 **src/main/java/br/com/sistemaescola/Factory/**

**1. PessoaFactory.java** (50 linhas)
- Cria: `Aluno`, `Professor`, `Funcionario`
- Métodos:
  - `criarAluno()` - linha 11
  - `criarProfessor()` - linha 23
  - `criarFuncionario()` - linha 36

**2. AcademicoFactory.java** (71 linhas)
- Cria: `Disciplina`, `Turma`, `Boletim`, `Mensalidade`, `Docente`, `InscricaoExame`, `Avaliacao`
- Métodos:
  - `criarDisciplina()` - linha 11
  - `criarTurma()` - linha 18
  - `criarBoletim()` - linha 25
  - `criarMensalidade()` - linha 32 e 41
  - `criarDocente()` - linha 49
  - `criarInscricaoExame()` - linha 56
  - `criarAvaliacao()` - linha 63

**3. EnderecoFactory.java** (17 linhas)
- Cria: `Endereco`
- Método:
  - `criarEndereco()` - linha 11

#### Exemplo de Código (PessoaFactory):

```java
public class PessoaFactory {
    
    // Método estático que cria um Aluno
    public static Aluno criarAluno(
        String nome, 
        String cpf, 
        String dataNascimento, 
        Endereco endereco, 
        String ufrNascimento, 
        String localnascimento, 
        String matricula, 
        String anoIngresso, 
        String serie
    ) {
        // Cria e retorna o objeto pronto
        return new Aluno(nome, cpf, dataNascimento, endereco, 
                        ufrNascimento, localnascimento, 
                        matricula, anoIngresso, serie);
    }
    
    // Outros métodos: criarProfessor(), criarFuncionario()...
}
```

#### Como usar:

**SEM Factory (complicado):**
```java
Endereco endereco = new Endereco(55, 35);
Aluno aluno = new Aluno("João", "123.456.789-00", "01/01/2005", 
                        endereco, "MG", "Belo Horizonte", 
                        "2024001", "2024", "1º Ano");
```

**COM Factory (simples):**
```java
Endereco endereco = EnderecoFactory.criarEndereco(55, 35);
Aluno aluno = PessoaFactory.criarAluno("João", "123.456.789-00", 
                "01/01/2005", endereco, "MG", "Belo Horizonte", 
                "2024001", "2024", "1º Ano");
```

#### Analogia do Mundo Real:
A Factory é como um **restaurante fast-food**:
- Você não precisa saber como fazer o hambúrguer
- Você só pede "um BigMac" no balcão
- A cozinha (Factory) sabe todos os ingredientes e passos
- Você recebe o produto pronto para usar

---

### 3. 📦 PADRÃO DAO (Data Access Object)

#### O que é?
**DAO** separa a lógica de acesso ao banco de dados da lógica de negócio, criando uma camada intermediária.

#### Estrutura:
```java
public interface DAO<T> {
    void inserir(T entidade);
    void atualizar(T entidade);
    void deletar(T entidade);
    T buscar(Long id);
    List<T> listarTodos();
}
```

Cada DAO implementa operações CRUD:
- **C**reate (inserir)
- **R**ead (buscar, listarTodos)
- **U**pdate (atualizar)
- **D**elete (deletar)

#### Benefícios:
- ✅ Separa banco de dados da lógica de negócio
- ✅ Facilita manutenção
- ✅ Código reutilizável
- ✅ Fácil trocar banco de dados

---

## 📂 Localização Detalhada dos Arquivos

### 🎯 Arquivos Principais

| Arquivo | Caminho | Linhas | Descrição |
|---------|---------|--------|-----------|
| Main.java | `src/main/java/br/com/sistemaescola/` | 1309 | Classe principal com menus |
| JPAUtil.java | `src/main/java/br/com/sistemaescola/util/` | ~100 | Gerenciador JPA |
| persistence.xml | `src/main/resources/META-INF/` | ~50 | Configuração do banco |

### 🏭 Factories (Padrão Factory)

| Arquivo | Linhas | Métodos | Descrição |
|---------|--------|---------|-----------|
| PessoaFactory.java | 50 | 3 | Cria Aluno, Professor, Funcionário |
| AcademicoFactory.java | 71 | 7 | Cria Disciplina, Turma, Boletim, etc |
| EnderecoFactory.java | 17 | 1 | Cria Endereco |

### 🔒 DAOs (Padrão Singleton + DAO)

| Arquivo | Linhas | Linha Singleton | Descrição |
|---------|--------|-----------------|-----------|
| DAO.java | ~30 | - | Interface genérica |
| AlunoDAO.java | ~130 | 119-130 | CRUD de Alunos |
| ProfessorDAO.java | ~132 | 121-132 | CRUD de Professores |
| FuncionarioDAO.java | ~151 | 140-151 | CRUD de Funcionários |
| DisciplinaDAO.java | ~132 | 121-132 | CRUD de Disciplinas |
| TurmaDAO.java | ~132 | 121-132 | CRUD de Turmas |
| MensalidadeDAO.java | ~130 | 119-130 | CRUD de Mensalidades |
| AvaliacaoDAO.java | ~136 | 125-136 | CRUD de Avaliações |

### 📊 Models (Entidades)

| Arquivo | Descrição | Relacionamentos |
|---------|-----------|-----------------|
| Pessoa.java | Classe base abstrata | - |
| Aluno.java | Herda de Pessoa | Turma, Mensalidade, Boletim |
| Professor.java | Herda de Pessoa | Disciplina |
| Funcionario.java | Herda de Pessoa | - |
| Disciplina.java | Matéria/Curso | Professor, Turma |
| Turma.java | Sala/Classe | Alunos, Disciplina |
| Avaliacao.java | Prova/Trabalho | Aluno, Disciplina |
| Boletim.java | Notas do aluno | Aluno |
| Mensalidade.java | Pagamento | Aluno |
| Endereco.java | Localização | Pessoa |

---

## ⚙️ Funcionalidades do Sistema

### Menu ADMIN (Administrador)
1. **Gestão de Alunos**
   - Cadastrar novo aluno
   - Listar todos os alunos
   - Buscar aluno por ID ou matrícula
   - Atualizar dados do aluno
   - Remover aluno

2. **Gestão de Professores**
   - Cadastrar novo professor
   - Listar todos os professores
   - Buscar professor por ID
   - Atualizar dados do professor
   - Remover professor

3. **Gestão de Funcionários**
   - Cadastrar novo funcionário
   - Listar todos os funcionários
   - Buscar funcionário por ID
   - Atualizar dados
   - Remover funcionário

4. **Gestão de Disciplinas**
   - Cadastrar disciplina
   - Listar disciplinas
   - Associar professor à disciplina
   - Atualizar disciplina
   - Remover disciplina

5. **Gestão de Turmas**
   - Criar turma
   - Listar turmas
   - Matricular aluno em turma
   - Atualizar turma
   - Remover turma

6. **Gestão Financeira**
   - Registrar mensalidade
   - Consultar mensalidades
   - Associar mensalidade a aluno
   - Atualizar mensalidade

### Menu PROFESSOR
1. Consultar minhas disciplinas
2. Lançar avaliações
3. Consultar alunos da turma
4. Ver boletins

### Menu ALUNO
1. Consultar minhas disciplinas
2. Ver meu boletim
3. Consultar mensalidades
4. Ver minhas turmas

---

## 🧪 Testes Sugeridos

### 1. Teste do Padrão Singleton

**Objetivo:** Verificar se o Singleton funciona corretamente

**Passos:**
```java
// Teste 1: Verificar mesma instância
AlunoDAO dao1 = AlunoDAO.getInstance();
AlunoDAO dao2 = AlunoDAO.getInstance();

// Devem ser o mesmo objeto
if (dao1 == dao2) {
    System.out.println("✅ SINGLETON OK: Mesma instância!");
} else {
    System.out.println("❌ ERRO: Instâncias diferentes!");
}

// Teste 2: Verificar endereço de memória
System.out.println("Endereço dao1: " + dao1);
System.out.println("Endereço dao2: " + dao2);
// Devem mostrar o mesmo endereço
```

**Resultado Esperado:**
```
✅ SINGLETON OK: Mesma instância!
Endereço dao1: AlunoDAO@15db9742
Endereço dao2: AlunoDAO@15db9742
```

### 2. Teste do Padrão Factory

**Objetivo:** Verificar criação de objetos pela Factory

**Passos:**
```java
// Teste 1: Criar Aluno com Factory
Endereco end = EnderecoFactory.criarEndereco(55, 35);
Aluno aluno = PessoaFactory.criarAluno(
    "Maria Silva", 
    "111.222.333-44", 
    "15/03/2008",
    end, 
    "MG", 
    "Uberlândia", 
    "2024001", 
    "2024", 
    "1º Ano"
);

// Verificar se foi criado corretamente
System.out.println("Nome: " + aluno.getNome());
System.out.println("CPF: " + aluno.getCpf());
System.out.println("Matrícula: " + aluno.getMatricula());
```

**Resultado Esperado:**
```
Nome: Maria Silva
CPF: 111.222.333-44
Matrícula: 2024001
```

### 3. Teste CRUD Completo (DAO)

**Objetivo:** Testar operações de banco de dados

**Cenário A: Inserir e Buscar**
```java
// 1. Criar aluno
Endereco endereco = EnderecoFactory.criarEndereco(55, 31);
Aluno aluno = PessoaFactory.criarAluno(
    "João Teste", "999.999.999-99", "01/01/2000",
    endereco, "SP", "São Paulo", "TEST001", "2024", "2º Ano"
);

// 2. Inserir no banco
AlunoDAO.getInstance().inserir(aluno);
System.out.println("✅ Aluno inserido com ID: " + aluno.getId());

// 3. Buscar do banco
Aluno buscado = AlunoDAO.getInstance().buscar(aluno.getId());
System.out.println("✅ Aluno encontrado: " + buscado.getNome());
```

**Cenário B: Atualizar**
```java
// 1. Buscar aluno existente
Aluno aluno = AlunoDAO.getInstance().buscar(1L);

// 2. Modificar dados
aluno.setSerie("3º Ano");

// 3. Atualizar no banco
AlunoDAO.getInstance().atualizar(aluno);
System.out.println("✅ Aluno atualizado para: " + aluno.getSerie());
```

**Cenário C: Listar Todos**
```java
List<Aluno> alunos = AlunoDAO.getInstance().listarTodos();
System.out.println("Total de alunos: " + alunos.size());

for (Aluno a : alunos) {
    System.out.println("- " + a.getNome() + " (Matrícula: " + a.getMatricula() + ")");
}
```

**Cenário D: Deletar**
```java
Aluno aluno = AlunoDAO.getInstance().buscar(1L);
AlunoDAO.getInstance().deletar(aluno);
System.out.println("✅ Aluno removido com sucesso");

// Verificar se foi removido
Aluno verificar = AlunoDAO.getInstance().buscar(1L);
if (verificar == null) {
    System.out.println("✅ Confirmado: Aluno não existe mais");
}
```

### 4. Teste de Relacionamentos

**Objetivo:** Testar associações entre entidades

**Teste: Aluno com Turma e Mensalidade**
```java
// 1. Criar aluno
Aluno aluno = /* criar aluno */;
AlunoDAO.getInstance().inserir(aluno);

// 2. Criar turma
Turma turma = AcademicoFactory.criarTurma("1A", 2024, 30);
TurmaDAO.getInstance().inserir(turma);

// 3. Associar aluno à turma
aluno.setTurma(turma);
AlunoDAO.getInstance().atualizar(aluno);

// 4. Criar mensalidade para o aluno
Mensalidade mens = AcademicoFactory.criarMensalidade(
    500.0, "0%", "10/01/2024", aluno
);
MensalidadeDAO.getInstance().inserir(mens);

// 5. Verificar relacionamentos
Aluno verificar = AlunoDAO.getInstance().buscar(aluno.getId());
System.out.println("Turma do aluno: " + verificar.getTurma().getNumeroTurma());
```

### 5. Teste de Performance do Singleton

**Objetivo:** Medir tempo de acesso com Singleton

```java
long inicio = System.currentTimeMillis();

// Chamar getInstance 1000 vezes
for (int i = 0; i < 1000; i++) {
    AlunoDAO dao = AlunoDAO.getInstance();
}

long fim = System.currentTimeMillis();
System.out.println("Tempo para 1000 chamadas: " + (fim - inicio) + "ms");
// Deve ser muito rápido (< 10ms) pois retorna instância existente
```

### 6. Teste de Thread Safety (Singleton)

**Objetivo:** Verificar se Singleton é seguro para múltiplas threads

```java
// Criar 10 threads que tentam obter a instância
for (int i = 0; i < 10; i++) {
    new Thread(() -> {
        AlunoDAO dao = AlunoDAO.getInstance();
        System.out.println(Thread.currentThread().getName() + ": " + dao);
    }).start();
}

// Todos devem mostrar o mesmo endereço de memória
```

### 7. Checklist de Testes Manuais

**Menu e Navegação:**
- [ ] Login com funcionário (ADMIN)
- [ ] Login com professor
- [ ] Login com aluno
- [ ] Navegação entre menus
- [ ] Logout funcionando
- [ ] Voltar ao menu anterior

**CRUD de Alunos:**
- [ ] Cadastrar aluno novo
- [ ] Listar todos os alunos
- [ ] Buscar aluno por ID
- [ ] Buscar aluno por matrícula
- [ ] Atualizar dados do aluno
- [ ] Remover aluno
- [ ] Validar campos obrigatórios

**CRUD de Professores:**
- [ ] Cadastrar professor
- [ ] Listar professores
- [ ] Buscar por ID
- [ ] Atualizar dados
- [ ] Remover professor

**Gestão Acadêmica:**
- [ ] Criar disciplina
- [ ] Associar professor à disciplina
- [ ] Criar turma
- [ ] Matricular aluno em turma
- [ ] Lançar avaliação
- [ ] Gerar boletim

**Gestão Financeira:**
- [ ] Registrar mensalidade
- [ ] Associar mensalidade a aluno
- [ ] Consultar mensalidades pendentes
- [ ] Atualizar status de pagamento

---

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 17+**: Linguagem principal
- **JPA (Jakarta Persistence API)**: Mapeamento objeto-relacional
- **Hibernate**: Implementação do JPA
- **Maven**: Gerenciador de dependências

### Banco de Dados
- Configurado via `persistence.xml`
- Suporte para: MySQL, PostgreSQL, H2, etc.

### Padrões e Boas Práticas
- **MVC** (Model-View-Controller): Separação de camadas
- **Singleton**: Instância única dos DAOs
- **Factory**: Criação centralizada de objetos
- **DAO**: Separação da lógica de banco de dados
- **Interface**: Contratos com DAO<T>

---

## 📖 Como Executar o Sistema

### Pré-requisitos
1. Java JDK 17 ou superior
2. Maven instalado
3. Banco de dados configurado

### Passos

**1. Compilar o projeto:**
```bash
mvn clean compile
```

**2. Executar:**
```bash
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.Main"
```

**OU usar o arquivo executável:**
```bash
# Windows
executar-sistema.bat
```

**3. Login inicial:**
- É necessário ter ao menos um funcionário cadastrado no banco
- Use as credenciais de um funcionário para acessar como ADMIN

---

## 🎓 Conceitos Importantes para Entender

### 1. O que é uma Instância?
Uma **instância** é um objeto criado a partir de uma classe. É como uma "cópia" que ocupa memória.

**Exemplo:**
```java
Aluno aluno1 = new Aluno();  // Instância 1
Aluno aluno2 = new Aluno();  // Instância 2 (diferente da 1)
```

### 2. O que é Estático (static)?
`static` significa que pertence à **classe**, não ao objeto.

**Exemplo:**
```java
public class Contador {
    static int total = 0;  // Compartilhado por todos
    
    public Contador() {
        total++;  // Todos incrementam o mesmo contador
    }
}
```

### 3. O que é Sincronizado (synchronized)?
`synchronized` garante que apenas **uma thread por vez** execute o método, evitando problemas de concorrência.

**Analogia:** É como uma porta de banheiro com tranca. Só uma pessoa por vez pode usar.

### 4. Thread Safety
Um código **thread-safe** funciona corretamente mesmo quando várias threads (linhas de execução) tentam acessá-lo ao mesmo tempo.

---

## 📊 Diagrama de Classes Simplificado

```
┌─────────────────┐
│     Pessoa      │ (abstrata)
├─────────────────┤
│ - nome          │
│ - cpf           │
│ - dataNasc      │
│ - endereco      │
└────────┬────────┘
         │
    ┌────┴────┬────────────┬────────────┐
    │         │            │            │
┌───▼───┐ ┌──▼────┐ ┌─────▼──────┐    │
│ Aluno │ │ Prof. │ │ Funcionario│    │
└───┬───┘ └───┬───┘ └────────────┘    │
    │         │                        │
    │    ┌────▼─────┐                 │
    │    │Disciplina│                 │
    │    └────┬─────┘                 │
    │         │                        │
    ├─────────┼────────────────────────┘
    │         │
┌───▼───┐ ┌─▼────┐
│ Turma │ │Aval. │
└───────┘ └──────┘
```

---

## 🔍 Resumo dos Padrões

| Padrão | Onde | Por quê | Benefício |
|--------|------|---------|-----------|
| **Singleton** | Todos os DAOs | Única instância | Economia de memória e controle |
| **Factory** | PessoaFactory, AcademicoFactory, EnderecoFactory | Criação centralizada | Código limpo e manutenível |
| **DAO** | Camada de acesso a dados | Separação de responsabilidades | Fácil manutenção do banco |

---

## 📝 Notas Finais

Este sistema foi desenvolvido com foco em:
- ✅ **Boas práticas** de programação
- ✅ **Padrões de projeto** reconhecidos
- ✅ **Código limpo** e legível
- ✅ **Separação de responsabilidades**
- ✅ **Facilidade de manutenção**

O uso de **Singleton** nos DAOs garante que todo o sistema use as mesmas instâncias para acesso ao banco, evitando conflitos e melhorando performance.

O uso de **Factory** simplifica a criação de objetos complexos, mantendo o código organizado e fácil de entender.

---

## 🆘 Dúvidas Frequentes

**1. Por que não posso fazer `new AlunoDAO()`?**
Porque o construtor é privado (implicitamente). Você DEVE usar `AlunoDAO.getInstance()`.

**2. Quantas instâncias de AlunoDAO existem?**
**Apenas UMA** em todo o sistema, graças ao Singleton.

**3. Posso ter Singleton sem Factory?**
Sim! São padrões independentes. Este projeto usa ambos.

**4. O que acontece se duas threads chamarem getInstance() ao mesmo tempo?**
O `synchronized` garante que apenas uma execute por vez, evitando criar duas instâncias.

**5. Factory é obrigatório?**
Não, mas facilita muito a criação de objetos complexos e deixa o código mais limpo.

---

**Versão:** 1.0  
**Data:** Dezembro 2025  
**Autor:** Sistema de Gestão Escolar  
