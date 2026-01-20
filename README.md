# Calculador de Médias - Aula 06

## Descrição
Sistema simples em Java que calcula a média de um aluno a partir de duas notas e determina se ele foi aprovado ou reprovado.

## Funcionalidades

### 1. Entrada de Dados
- **Nome do Aluno**: Solicita e valida o nome do aluno (aceita apenas letras e espaços)
- **Nota 1**: Solicita a primeira nota (validação entre 0 e 10)
- **Nota 2**: Solicita a segunda nota (validação entre 0 e 10)

### 2. Cálculo da Média
- Calcula a média aritmética simples: `(nota1 + nota2) / 2`
- Exibe o resultado com 2 casas decimais

### 3. Verificação de Aprovação
- **Aprovado**: Média >= 7.0
- **Reprovado**: Média < 7.0

## Recursos Utilizados

### Classes e Bibliotecas Java
- **Scanner**: Leitura de dados do usuário via console
- **Locale**: Configuração de formato numérico (US) para aceitar ponto como separador decimal
- **Thread.sleep()**: Criação de efeitos de carregamento com pausas

### Estruturas de Controle
- **while (true)**: Loops infinitos para validação de entrada
- **if/else**: Condicionais para validação e verificação de aprovação
- **for**: Loop para animação de carregamento

### Validações Implementadas
1. **Validação de Nome**: 
   - Regex `[\\p{L} ]+` para aceitar apenas letras Unicode e espaços
   - Método `trim()` para remover espaços extras
   - Método `matches()` para verificar padrão

2. **Validação de Notas**:
   - Verifica se a nota está entre 0 e 10
   - Mensagens de erro descritivas

### Formatação
- **printf()**: Formatação de saída com `%.2f` para exibir números com 2 casas decimais

## Como Executar

### Compilar
```bash
javac Main.java
```

### Executar
```bash
java Main
```

## Exemplo de Uso

```
Seja bem vindo ao calculador de médias! 

Carregando......

Digite o nome do aluno: João Silva
Digite a primeira nota de João Silva: 8.5
Digite a segunda nota de João Silva: 7.0

Calculando a média final......

A média final é de 7.75
Ele esta aprovado
```

## Conceitos Aprendidos
- Entrada e saída de dados em Java
- Validação de dados do usuário
- Uso de expressões regulares (Regex)
- Manipulação de Strings
- Tratamento de exceções com `throws InterruptedException`
- Formatação de números
- Estruturas de repetição e decisão
- Experiência do usuário com animações simples