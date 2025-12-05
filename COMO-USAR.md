# 🚀 GUIA RÁPIDO DE EXECUÇÃO

## Passo a Passo para Usar o Sistema

### 1️⃣ **PRIMEIRA VEZ - Popular o Banco de Dados**

Abra o terminal no diretório do projeto e execute:

```bash
# Windows
popular-dados.bat

# Ou manualmente
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.util.PopularBancoDados"
```

**Aguarde a mensagem:**
```
✅ DADOS INSERIDOS COM SUCESSO!
```

Isso criará automaticamente:
- 2 Funcionários (Admin)
- 5 Professores  
- 10 Alunos
- 5 Disciplinas (Matemática, Português, História, Física, Química)
- 10 Turmas (2 salas: Sala 101 e Sala 102)
- Matrículas dos alunos
- Mensalidades (5 meses para cada aluno)
- Notas finais
- Boletins

---

### 2️⃣ **Executar o Sistema Principal**

```bash
# Windows
executar-sistema.bat

# Ou manualmente
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.Main"
```

---

### 3️⃣ **Fazer Login**

O sistema mostrará o menu de login:

```
╔════════════════════════════════════════╗
║            LOGIN DO SISTEMA            ║
╚════════════════════════════════════════╝
1. Login como ADMINISTRADOR
2. Login como PROFESSOR
3. Login como ALUNO
0. Sair do Sistema
```

---

## 🔐 **CREDENCIAIS DE TESTE**

### **OPÇÃO 1: Login como ADMINISTRADOR**

Escolha opção `1` e use:
- **Usuário:** `admin1`
- **Senha:** `senha123`

**Funcionalidades disponíveis:**
- Gerenciar TUDO no sistema
- Criar, editar, excluir Alunos, Professores, Funcionários
- Criar Disciplinas e Turmas
- Atribuir professores
- Gerenciar mensalidades
- Relatórios completos

---

### **OPÇÃO 2: Login como PROFESSOR**

Escolha opção `2` e use:

**Professor João Silva:**
- **CPF:** `100.200.300-00`
- **ID Professor:** `PROF001`

**Profa. Ana Santos:**
- **CPF:** `100.200.300-01`
- **ID Professor:** `PROF002`

**Funcionalidades disponíveis:**
- Ver suas turmas
- Ver alunos das suas turmas
- Lançar notas
- Criar avaliações
- Consultar boletins

---

### **OPÇÃO 3: Login como ALUNO**

Escolha opção `3` e use:

**Lucas Ferreira:**
- **CPF:** `200.300.400-00`
- **Matrícula:** `20250001`

**Beatriz Souza:**
- **CPF:** `200.300.400-01`
- **Matrícula:** `20250002`

**Gabriel Mendes:**
- **CPF:** `200.300.400-02`
- **Matrícula:** `20250003`

**Funcionalidades disponíveis:**
- Ver disciplinas matriculadas
- Ver boletim com notas
- Ver mensalidades (pagas/pendentes)
- Matricular-se em novas disciplinas
- Fazer inscrição em exames

---

## 📋 **Exemplos de Uso**

### **Como Administrador:**

1. Login com `admin1` / `senha123`
2. Escolha `1 - Gerenciar Alunos`
3. Escolha `2 - Listar Todos os Alunos`
4. Veja a lista completa de 10 alunos cadastrados

### **Como Professor:**

1. Login com CPF `100.200.300-00` e ID `PROF001`
2. Escolha `1 - Minhas Turmas`
3. Veja as turmas que você leciona
4. Escolha `3 - Lançar Notas` para registrar notas dos alunos

### **Como Aluno:**

1. Login com CPF `200.300.400-00` e Matrícula `20250001`
2. Escolha `2 - Meu Boletim`
3. Veja suas notas em todas as disciplinas
4. Escolha `3 - Minhas Mensalidades`
5. Veja quais mensalidades estão pagas e pendentes

---

## ⚡ **Comandos Úteis**

```bash
# Compilar o projeto
mvn clean compile

# Compilar e criar JAR
mvn clean package

# Popular banco de dados
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.util.PopularBancoDados"

# Executar sistema principal
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.Main"

# Verificar dependências
mvn dependency:tree
```

---

## 🗄️ **Verificar Dados no Banco**

Se quiser verificar os dados diretamente no banco NeonDB, acesse:
- URL: `jdbc:postgresql://ep-cool-fire-acx8whhu-pooler.sa-east-1.aws.neon.tech/neondb`
- User: `neondb_owner`
- Password: `npg_A5se4tomKwEJ`

**Tabelas criadas:**
- `pessoas`
- `alunos`
- `professores`
- `funcionarios`
- `disciplinas`
- `turmas`
- `mensalidades`
- `boletins`
- `notas_finais`
- `disciplinas_matriculadas`
- `turma_alunos` (tabela de junção)

---

## 🐛 **Solução de Problemas**

### **Erro de conexão com banco:**
- Verifique sua conexão com internet
- NeonDB requer SSL (`sslmode=require`)

### **Erro ao compilar:**
```bash
mvn clean install -U
```

### **Limpar e recompilar:**
```bash
mvn clean
mvn compile
```

### **Ver logs detalhados:**
- Os logs SQL aparecem no console (`hibernate.show_sql = true`)
- Verifique erros no console

---

## 📊 **Dados Gerados**

Após executar `PopularBancoDados`, você terá:

```
👔 Funcionários:          2
👨‍🏫 Professores:           5
🎓 Alunos:                10
📚 Disciplinas:           5
🏛️  Turmas:                10
📝 Matrículas:            30+
💰 Mensalidades:          50
📊 Notas Finais:          30+
```

---

## ✅ **Pronto para Usar!**

O sistema está completamente funcional e pronto para testes e demonstrações! 🎉
