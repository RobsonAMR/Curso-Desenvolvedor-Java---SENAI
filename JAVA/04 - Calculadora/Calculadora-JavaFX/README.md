
<div align="center">

<img src="src/main/resources/icone.png" width="130">

# CALCULADORA OPERACIONAL

### Standard & Scientific Edition

![Versão](https://img.shields.io/badge/Versão-1.0.0-gold)
![Java](https://img.shields.io/badge/Java-21-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Windows](https://img.shields.io/badge/Windows-64_bits-blue)
![Status](https://img.shields.io/badge/Status-Concluído-green)

**Segurança • Precisão • Tecnologia**

Desenvolvido por **Robson Almeida**

</div>

---

## Sobre o projeto

A Calculadora Operacional é uma aplicação desktop desenvolvida em Java, com interface gráfica JavaFX, que reúne operações matemáticas básicas e científicas, gerenciamento de histórico e exportação de relatórios em PDF.

O projeto foi desenvolvido durante o curso de Desenvolvedor Java do SENAI, aplicando conceitos de programação orientada a objetos, tratamento de exceções, interfaces gráficas, persistência de dados e distribuição de aplicações para Windows.

## Funcionalidades

### Calculadora padrão

- Adição, subtração, multiplicação e divisão.
- Cálculo de porcentagem.
- Inversão de sinal.
- Entrada de números decimais.
- Exclusão de caracteres.
- Suporte ao teclado físico.
- Tratamento de operações inválidas.

### Calculadora científica

- Raiz quadrada.
- Potenciação.
- Quadrado de um número.
- Seno, cosseno e tangente em graus.
- Logaritmo decimal e natural.
- Fatorial.
- Inverso multiplicativo.
- Constantes matemáticas π e e.

### Histórico de operações

- Registro automático dos cálculos.
- Armazenamento local.
- Data e horário das operações.
- Cópia dos registros.
- Exclusão do histórico mediante confirmação.
- Exportação de relatórios em PDF.

### Interface gráfica

- Identidade visual em azul-marinho e dourado.
- Alternância entre os modos padrão e científico.
- Interface redimensionável.
- Splash Screen animada.
- Ícone personalizado.
- Janelas independentes para gerenciamento do histórico.

## Demonstração

<div align="center">

### Calculadora padrão e científica

<img src="screenshots/calculadora-padrao.png" width="280">
<img src="screenshots/calculadora-cientifica.png" width="280">

### Histórico de operações

<img src="screenshots/historico.png" width="400">

### Relatório em PDF

<img src="screenshots/relatorio-pdf.png" width="450">

### Splash Screen

<img src="screenshots/splash.png" width="450">

### Instalador personalizado

<img src="screenshots/instalador.png" width="500">

</div>

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Desenvolvimento da aplicação |
| JavaFX | Interface gráfica |
| FXML | Estrutura das interfaces |
| CSS | Personalização visual |
| Maven | Gerenciamento de dependências |
| Apache PDFBox | Geração de relatórios PDF |
| Scene Builder | Desenvolvimento visual |
| JPackage | Empacotamento da aplicação |
| WiX Toolset | Geração dos instaladores |
| PowerShell | Automação dos recursos visuais |
| Git e GitHub | Controle de versão |

## Arquitetura do projeto

```text
Calculadora-JavaFX/
├── src/
│   └── main/
│       ├── java/br/com/calculadora/
│       │   ├── App.java
│       │   ├── Controller.java
│       │   ├── Operacoes.java
│       │   ├── Historico.java
│       │   ├── HistoricoController.java
│       │   ├── RelatorioPDF.java
│       │   ├── SplashController.java
│       │   └── Launcher.java
│       └── resources/
│           ├── calculadora.fxml
│           ├── historico.fxml
│           ├── splash.fxml
│           ├── style.css
│           ├── historico.css
│           ├── splash.css
│           ├── icone.png
│           └── icone.ico
├── screenshots/
├── instalador-recursos/
├── pom.xml
└── README.md
```

## Instalação no Windows

Os instaladores serão disponibilizados na seção Releases deste repositório.

### Requisitos

- Windows 64 bits.
- Espaço disponível para instalação.
- Não é necessário instalar o Java separadamente, pois o ambiente de execução acompanha o instalador.

### Download

[Acessar GitHub Releases](https://github.com/RobsonAMR/Curso-Desenvolvedor-Java---SENAI/releases)

Formatos de distribuição:

- CalculadoraOperacional-1.0.0.exe
- CalculadoraOperacional-1.0.0.msi

## Executar pelo código-fonte

### Pré-requisitos

- JDK 21.
- Apache Maven.
- Git.

Clone o repositório:

```bash
git clone https://github.com/RobsonAMR/Curso-Desenvolvedor-Java---SENAI.git
```

Acesse a pasta do projeto:

```bash
cd "Curso-Desenvolvedor-Java---SENAI/JAVA/04 - Calculadora/Calculadora-JavaFX"
```

Execute a aplicação:

```bash
mvn javafx:run
```

Para compilar:

```bash
mvn package
```

## Testes e validação

A versão 1.0.0 passou por testes manuais de:

- Operações matemáticas básicas e científicas.
- Tratamento de erros.
- Redimensionamento da interface.
- Entrada pelo teclado.
- Persistência do histórico.
- Exportação de relatórios PDF.
- Inicialização da aplicação.
- Instalação e desinstalação.
- Criação de atalhos.
- Personalização dos instaladores.
- Funcionamento dos pacotes MSI e EXE.

## Conhecimentos aplicados

- Programação orientada a objetos.
- Encapsulamento.
- Separação de responsabilidades.
- Tratamento de exceções.
- Manipulação de arquivos.
- Desenvolvimento de interfaces gráficas.
- Eventos e controladores.
- Gerenciamento de dependências.
- Geração de documentos PDF.
- Empacotamento e distribuição de software.
- Controle de versão.

## Histórico de versões

### Versão 1.0.0

- Primeira versão estável.
- Calculadora padrão e científica.
- Histórico persistente de operações.
- Exportação de relatórios em PDF.
- Interface gráfica personalizada.
- Splash Screen animada.
- Instaladores Windows em português.

## Autor

**Robson Almeida**

Estudante de Desenvolvimento Java — SENAI.

[GitHub](https://github.com/RobsonAMR)

---

<div align="center">

**CALCULADORA OPERACIONAL**

Segurança • Precisão • Tecnologia

Desenvolvido por Robson Almeida

</div>
