# Requisitos do Sistema - Inventário da Conservatória

Este documento especifica os requisitos funcionais, não funcionais e técnicos para a aplicação de ambiente de trabalho **Inventário da Conservatória**, desenvolvida em Java Swing.

## Requisitos Técnicos e de Ambiente:
Compatibilidade com Java 17 ou superior.  Configuração de construção e empacotamento com Apache Maven.  
Arquitetura autónoma e portátil zero dependência de bases de dados externas. 

## 1. Requisitos Funcionais (RF)
- **RF01 - Registo de Itens:** O sistema deve permitir ao operador registar novos itens no inventário introduzindo os seguintes atributos obrigatórios e opcionais:
  - **Nome:** Designação do item (campo obrigatório).
  - **Categoria:** Seleção a partir de uma lista pré-definida (*Móveis*, *Informática*, *Livros de Registos*, *Equipamento Elétrico*).
  - **Data de Aquisição:** Data em formato estrito `dd/MM/yyyy`.
  - **Observações:** Campo descritivo opcional.
- **RF02 - Validação de Dados:** O sistema deve validar a introdução de dados, impedindo o registo caso o campo de nome esteja vazio ou se a data introduzida não corresponder ao formato válido.
- **RF03 - Consulta Geral e Específica:** O sistema deve disponibilizar menus de consulta para:
  - Visualizar todos os itens registados em memória.
  - Filtrar os itens por categoria específica.
  - Pesquisar itens por correspondência parcial no nome.
- **RF04 - Gestão e Exclusão:** O operador deve poder remover itens selecionados tanto da lista principal como das janelas de consulta, mediante uma caixa de diálogo de confirmação prévia (`JOptionPane`).
- **RF05 - Exportação / Impressão de Dados:** O sistema deve permitir exportar os dados do inventário (geral ou filtrado por categoria) para ficheiro de texto em disco (`.txt`).


## 2. Requisitos Não Funcionais (RNF)
- **RNF01 - Usabilidade e Interface:** A interface gráfica deve ser construída em Java Swing, apresentando um layout limpo, intuitivo, com janelas centradas automaticamente no ecrã e menus de contexto acessíveis por clique direito.
- **RNF02 - Integridade e Codificação de Caracteres:** A persistência em ficheiro de texto deve garantir obrigatoriamente a codificação **UTF-8** (`StandardCharsets.UTF_8`) para assegurar a correta representação de caracteres acentuados da língua portuguesa.
- **RNF03 - Gestão de Recursos:** A escrita de ficheiros deve utilizar o padrão estrutural *try-with-resources* para assegurar a libertação imediata de streams de I/O e evitar fugas de recursos (*resource leaks*).
- **RNF04 - Concorrência e Threading:** Toda a criação e manipulação de componentes gráficos deve ser executada de forma segura através da *Event Dispatch Thread* (`SwingUtilities.invokeLater`).

## 3. Requisitos Técnicos e de Ambiente
- **RT01 - Linguagem e Runtime:** Desenvolvido em linguagem **Java**, compatível com a versão **Java 17** ou superior.
- **RT02 - Ferramenta de Construção:** Configurado com gestor de dependências e empacotamento **Apache Maven** (`pom.xml`).
- **RT03 - Portabilidade:** Sendo uma aplicação Java Swing, deve executar sem dependências externas de base de dados (armazenamento em memória volátil durante a execução e exportação opcional baseada em ficheiro de texto).
