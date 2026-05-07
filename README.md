# Bridge Generator 

Um sistema gerador de documentos multiplataforma desenvolvido para demonstrar a aplicação prática do **Design Pattern Bridge**.

O projeto utiliza um back-end robusto em Java com Spring Boot e uma interface moderna e interativa em React.

## O Problema
Imagine que precisamos gerar diferentes tipos de documentos (Nota Fiscal, Proposta Comercial, Contrato) em diversos formatos (PDF, HTML, JSON). Se usássemos herança comum, teríamos uma "explosão de classes" como `NotaFiscalPDF`, `NotaFiscalHTML`, `PropostaPDF`, etc. Isso torna a manutenção insustentável.

## Padrão Bridge
Apliquei o padrão **Bridge** para separar a **Abstração** (o que o documento é) da sua **Implementação** (como ele é exportado).

Com essa estrutura:
- Os **Documentos** podem evoluir independentemente dos **Formatos**.
- Adicionar um novo formato (como CSV) não exige alteração em nenhum código de Nota Fiscal ou Contrato.
- O código respeita o princípio **Open/Closed (OCP)** do SOLID.

## Tecnologias Utilizadas:

### Back-end
- **Java 21**
- **Spring Boot 4.0.6**
- **Maven** (Gerenciador de dependências)
- **Padrões:** Bridge Pattern, Factory Pattern (para instanciar os geradores).

### Front-end
- **React.js**
- **Biblioteca jsPDF:** Utilizada para processar e gerar o arquivo .PDF real diretamente no navegador.
- **CSS3:** Estilização personalizada para uma experiência de usuário limpa.

## Como Executar o Projeto

### 1. Pré-requisitos
- JDK 21 (LTS).
- Node.js instalado.
- IntelliJ IDEA ou Eclipse.

### 2. Rodando o Back-end (Java)
1. Importe o projeto na pasta `bridge-api` na sua IDE.
2. Aguarde o Maven baixar as dependências.
3. Execute a classe `BridgeApiApplication.java`.
4. A API estará rodando em: `http://localhost:8080`.

### 3. Rodando o Front-end (React)
1. Abra o terminal na pasta `bridge-front`.
2. Instale as dependências:
   ```bash
   npm install