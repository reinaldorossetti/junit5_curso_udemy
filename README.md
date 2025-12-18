# JUnit 5 - Curso Udemy

## 📋 Sobre o Projeto

Este é um projeto educacional desenvolvido como parte do curso de JUnit 5 na Udemy. O projeto demonstra a implementação de testes unitários utilizando JUnit 5 (Jupiter) e integração com Allure Reports para geração de relatórios visuais e detalhados dos testes.

O projeto consiste em uma aplicação simples de **Calculadora** que implementa operações matemáticas básicas (soma, subtração, multiplicação, divisão e potência), com uma suíte completa de testes unitários que demonstram as melhores práticas de testes em Java.

## 🛠️ Tecnologias Utilizadas

- **Java 23** - Linguagem de programação
- **JUnit 5.11.0** - Framework de testes unitários
- **Allure 2.29.0** - Framework para geração de relatórios de testes
- **Maven 3.x** - Gerenciamento de dependências e build
- **AspectJ 1.9.25.1** - Para integração com Allure

## 📁 Estrutura do Projeto

```
junit5_curso_udemy/
├── src/
│   ├── main/java/
│   │   └── org/example/
│   │       ├── Calculadora.java    # Classe principal com operações matemáticas
│   │       └── Main.java
│   └── test/java/
│       └── org/example/
│           └── CalculadoraTest.java # Testes unitários da Calculadora
├── allure-results/                  # Resultados dos testes para o Allure
├── pom.xml                          # Configuração do Maven
└── README.md
```

## 🧪 Funcionalidades Testadas

A classe `Calculadora` implementa as seguintes operações:
- ➕ **Soma** - Adição de dois números inteiros
- ➖ **Subtração** - Subtração de dois números inteiros
- ✖️ **Multiplicação** - Multiplicação de dois números inteiros
- ➗ **Divisão** - Divisão de dois números (retorna double)
- 🔢 **Potência** - Cálculo de potenciação

Os testes cobrem:
- Operações com números positivos
- Operações com números negativos
- Casos especiais (multiplicação por zero, divisão por zero)
- Validação de exceções (ArithmeticException para divisão por zero)

## 🚀 Como Executar os Testes

### Pré-requisitos

- Java JDK 23 ou superior instalado
- Maven 3.x instalado
- Allure CLI instalado (opcional, para visualizar relatórios)

### Executando os Testes Unitários

Para executar todos os testes do projeto, use o comando Maven:

```bash
mvn clean test
```

Este comando irá:
1. Limpar builds anteriores
2. Compilar o código-fonte
3. Executar todos os testes unitários
4. Gerar os resultados no diretório `allure-results/`

### Executando Testes Específicos

Para executar apenas uma classe de teste específica:

```bash
mvn test -Dtest=CalculadoraTest
```

### Opções Adicionais do Maven Surefire

O projeto está configurado com o plugin Maven Surefire que inclui:
- Suporte ao AspectJ para integração com Allure
- Suporte a recursos preview do Java
- Configurações de JVM para compatibilidade

## 📊 Gerando e Visualizando Relatórios Allure

### Gerando os Resultados

Os resultados são gerados automaticamente na pasta `allure-results/` quando você executa os testes com `mvn test`.

### Visualizando o Relatório Allure

#### Opção 1: Usando o Maven Plugin

```bash
mvn allure:serve
```

Este comando irá:
1. Gerar o relatório HTML a partir dos resultados
2. Iniciar um servidor web local
3. Abrir automaticamente o relatório no navegador padrão

#### Opção 2: Gerando Relatório Estático

Para gerar um relatório HTML estático:

```bash
mvn allure:report
```

O relatório será gerado em `target/site/allure-maven-plugin/` e pode ser aberto manualmente no navegador.

#### Opção 3: Usando Allure CLI (se instalado)

Se você tem o Allure CLI instalado globalmente:

```bash
# Gerar e servir o relatório
allure serve allure-results

# Ou gerar apenas o relatório
allure generate allure-results -o allure-report --clean
```

### 📈 O que o Relatório Allure Oferece

O Allure Reports fornece:
- ✅ Visão geral do status dos testes (passou, falhou, quebrado)
- 📊 Gráficos e estatísticas de execução
- 🔍 Detalhamento de cada teste individual
- ⏱️ Tempo de execução de cada teste
- 📝 Histórico de execuções
- 🏷️ Organização por categorias e suítes
- 📎 Anexos e logs (quando configurados)

## 🎯 Recursos do JUnit 5 Demonstrados

Este projeto demonstra diversos recursos do JUnit 5:

- **@Test** - Marcação de métodos de teste
- **@DisplayName** - Nomes descritivos para testes
- **@Nested** - Organização de testes em classes aninhadas
- **@BeforeEach** - Configuração antes de cada teste
- **Assertions** - assertEquals, assertThrows
- **Testes Parametrizados** (se aplicável)
- **Lifecycle dos testes**

## 📝 Exemplo de Execução

```bash
# 1. Clone o repositório (se aplicável)
git clone <seu-repositorio>
cd junit5_curso_udemy

# 2. Execute os testes
mvn clean test

# 3. Visualize o relatório
mvn allure:serve
```

## 🔧 Configuração do Ambiente

### Instalando o Allure CLI (Opcional)

**Windows (usando Scoop):**
```bash
scoop install allure
```

**macOS (usando Homebrew):**
```bash
brew install allure
```

**Linux:**
```bash
# Baixe do site oficial: https://github.com/allure-framework/allure2/releases
```

## 📖 Recursos Adicionais

- [Documentação JUnit 5](https://junit.org/junit5/docs/current/user-guide/)
- [Documentação Allure](https://docs.qameta.io/allure/)
- [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)

## 👨‍💻 Autor

Projeto desenvolvido como material de estudo do curso de JUnit 5 na Udemy.

## 📄 Licença

Este projeto está sob a licença especificada no arquivo LICENSE.

---

⭐ **Dica:** Para uma melhor experiência, sempre execute `mvn clean test` antes de gerar os relatórios Allure para garantir que você está visualizando os resultados mais recentes!
