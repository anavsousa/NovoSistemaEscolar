# 🎓 Sistema de Gestão Escolar

Sistema completo de gestão escolar desenvolvido em Java com JPA/Hibernate e PostgreSQL (NeonDB).

## 📋 Funcionalidades

### 🔐 Sistema de Autenticação com 3 Níveis de Acesso:

#### 1. **ADMINISTRADOR/FUNCIONÁRIO** (Acesso Total)
- ✅ Gerenciar Alunos (CRUD completo)
- ✅ Gerenciar Professores (CRUD completo)
- ✅ Gerenciar Funcionários (CRUD completo)
- ✅ Gerenciar Disciplinas (CRUD completo)
- ✅ Gerenciar Turmas (CRUD completo + atribuir professores)
- ✅ Gerenciar Mensalidades (criar, listar, pagamentos, descontos)
- ✅ Relatórios Gerais
- ✅ Visualizar todos os dados do sistema

#### 2. **PROFESSOR** (Acesso Restrito - Suas Turmas)
- ✅ Visualizar suas turmas
- ✅ Visualizar alunos de suas turmas
- ✅ Lançar notas
- ✅ Criar avaliações
- ✅ Consultar boletins dos alunos
- ✅ Editar próprios dados

#### 3. **ALUNO** (Acesso Restrito - Dados Pessoais)
- ✅ Visualizar disciplinas matriculadas
- ✅ Visualizar boletim
- ✅ Visualizar mensalidades
- ✅ Realizar matrícula em disciplinas
- ✅ Inscrição em exames
- ✅ Editar próprios dados

---

## 🗂️ Estrutura do Projeto

```
NovoSistemaEscolar/
├── src/main/java/br/com/sistemaescola/
│   ├── Model/              (15 classes - Entidades JPA)
│   │   ├── Pessoa.java     (abstrata)
│   │   ├── Aluno.java
│   │   ├── Professor.java
│   │   ├── Funcionario.java
│   │   ├── Disciplina.java
│   │   ├── Turma.java
│   │   ├── Boletim.java
│   │   ├── Mensalidade.java
│   │   ├── DisciplinaMatriculada.java
│   │   ├── NotaFinal.java
│   │   ├── Endereco.java
│   │   ├── Avaliacao.java  (abstrata)
│   │   ├── TipoDeAvaliacao.java
│   │   ├── InscricaoExame.java
│   │   └── Docente.java
│   │
│   ├── DAO/                (8 DAOs + Interface)
│   │   ├── DAO.java
│   │   ├── AlunoDAO.java
│   │   ├── ProfessorDAO.java
│   │   ├── FuncionarioDAO.java
│   │   ├── DisciplinaDAO.java
│   │   ├── TurmaDAO.java
│   │   ├── MensalidadeDAO.java
│   │   ├── DisciplinaMatriculadaDAO.java
│   │   └── NotaFinalDAO.java
│   │
│   ├── Factory/            (3 Factory classes)
│   │   ├── PessoaFactory.java
│   │   ├── AcademicoFactory.java
│   │   └── EnderecoFactory.java
│   │
│   ├── util/
│   │   ├── JPAUtil.java
│   │   └── PopularBancoDados.java
│   │
│   └── Main.java
│
├── src/main/resources/
│   └── META-INF/
│       └── persistence.xml
│
├── pom.xml
├── popular-dados.bat       (Script para popular banco)
└── executar-sistema.bat    (Script para executar sistema)
```

---

## 🚀 Como Usar

### **1️⃣ Compilar o Projeto**
```bash
mvn clean install
```

### **2️⃣ Popular o Banco de Dados (PRIMEIRA VEZ)**

**Windows:**
```bash
popular-dados.bat
```

**Ou manualmente:**
```bash
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.util.PopularBancoDados"
```

Isso criará:
- ✅ 2 Funcionários (Admin)
- ✅ 5 Professores
- ✅ 10 Alunos
- ✅ 5 Disciplinas
- ✅ 10 Turmas (2 por disciplina)
- ✅ 30+ Matrículas
- ✅ 50 Mensalidades
- ✅ Notas finais para todos os alunos
- ✅ Boletins completos

### **3️⃣ Executar o Sistema**

**Windows:**
```bash
executar-sistema.bat
```

**Ou manualmente:**
```bash
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.Main"
```

---

## 🔐 Credenciais de Acesso (Dados de Teste)

### **👔 ADMIN:**
- **Usuário:** `admin1` | **Senha:** `senha123`
- **Usuário:** `admin2` | **Senha:** `senha123`

### **👨‍🏫 PROFESSOR** (use CPF + ID Professor):
- **Prof. João Silva**
  - CPF: `100.200.300-00`
  - ID Professor: `PROF001`

- **Profa. Ana Santos**
  - CPF: `100.200.300-01`
  - ID Professor: `PROF002`

### **🎓 ALUNO** (use CPF + Matrícula):
- **Lucas Ferreira**
  - CPF: `200.300.400-00`
  - Matrícula: `20250001`

- **Beatriz Souza**
  - CPF: `200.300.400-01`
  - Matrícula: `20250002`

---

## 📊 Dados Criados Automaticamente

### **Disciplinas:**
1. Matemática (Código: 101)
2. Português (Código: 102)
3. História (Código: 103)
4. Física (Código: 104)
5. Química (Código: 105)

### **Turmas (2 por disciplina):**
- **Sala 101** - Turno Matutino (08:00 - 10:00)
- **Sala 102** - Turno Vespertino (14:00 - 16:00)

### **Alunos:**
- 10 alunos distribuídos em 1º, 2º e 3º anos
- Cada aluno matriculado em 3-5 disciplinas aleatórias
- Mensalidades de 5 meses (algumas pagas, outras pendentes)
- Notas finais entre 4.0 e 10.0
- Boletins completos

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Maven 3.9.11**
- **JPA/Jakarta Persistence 3.1.0**
- **Hibernate 6.2.7**
- **PostgreSQL** (NeonDB Cloud)
- **JDBC Driver PostgreSQL 42.6.0**
- **SLF4J + Logback** (Logging)

---

## 📝 Configuração do Banco de Dados

O sistema está configurado para usar **NeonDB (PostgreSQL Cloud)**:

```xml
<property name="jakarta.persistence.jdbc.url" 
          value="jdbc:postgresql://ep-cool-fire-acx8whhu-pooler.sa-east-1.aws.neon.tech/neondb?sslmode=require"/>
<property name="jakarta.persistence.jdbc.user" value="neondb_owner"/>
<property name="jakarta.persistence.jdbc.password" value="npg_A5se4tomKwEJ"/>
```

**Hibernate configurado para:**
- `hibernate.hbm2ddl.auto = update` (cria/atualiza tabelas automaticamente)
- `hibernate.show_sql = true` (mostra SQL no console)

---

## 🎯 Funcionalidades Principais

### **Para ADMIN:**
- Cadastro completo de Alunos, Professores e Funcionários
- Criação de Disciplinas e Turmas
- Atribuição de Professores às Turmas
- Gerenciamento de Mensalidades (criar, aplicar descontos, registrar pagamentos)
- Relatórios completos do sistema

### **Para PROFESSOR:**
- Visualização de suas turmas
- Lista de alunos por turma
- Lançamento de notas
- Consulta de boletins dos alunos

### **Para ALUNO:**
- Visualização de disciplinas matriculadas
- Consulta de boletim com notas
- Visualização de mensalidades (pagas e pendentes)
- Auto-matrícula em disciplinas

---

## 🔗 Relacionamentos do Sistema

### **Herança:**
- Pessoa → Aluno, Professor, Funcionario

### **Um-para-Muitos (1:N):**
- Professor → Turmas
- Disciplina → Turmas
- Aluno → Mensalidades
- Aluno → DisciplinaMatriculada

### **Um-para-Um (1:1):**
- Aluno ↔ Boletim

### **Muitos-para-Muitos (N:N):**
- Turma ↔ Alunos

---

## 📧 Suporte

Para dúvidas ou problemas, verifique:
1. Se o Maven está instalado: `mvn --version`
2. Se o Java 17 está instalado: `java --version`
3. Se o banco de dados está acessível
4. Logs de erro no console

---

## ✅ Sistema Completo e Funcional!

**Desenvolvido seguindo:**
- ✅ Padrão MVC
- ✅ Factory Pattern
- ✅ DAO Pattern
- ✅ JPA/Hibernate Best Practices
- ✅ Clean Code
- ✅ SOLID Principles

---

**Versão:** 1.0-SNAPSHOT  
**Última atualização:** 31/10/2025
