# Inventário da Conservatória 🗂️

Aplicação de ambiente de trabalho desenvolvida em **Java Swing** para o registo, gestão e consulta do inventário de uma conservatória.

## 🚀 Melhorias Introduzidas na Versão Atual

- **Codificação UTF-8 Segura:** A exportação para ficheiro de texto utiliza codificação UTF-8 explícita (`StandardCharsets.UTF_8`), prevenindo problemas com caracteres acentuados.
- **Gestão Segura de Ficheiros:** Implementação de blocos *try-with-resources* na escrita de ficheiros para garantir que os fluxos são sempre fechados corretamente.
- **Validação Rigorosa de Dados:** Validação de campos vazios e verificação estrita de datas (`setLenient(false)`).
- **Melhoria Visual e de Utilizador (UX):** Centrado automático da janela no ecrã, espaçamentos cuidados nos painéis e limpeza automática dos campos após o registo.
- **Estrutura Completa de Repositório:** Inclui documentação técnica, ficheiro de licença, changelog e configuração Maven pronta para Java 17+.

## ⚙️ Requisitos

- Java 17 ou superior instalado.
- Maven (opcional, para compilação automatizada).

## 🔨 Como Compilar e Executar

### Com Maven:
```bash
mvn clean compile
mvn package
java -jar target/inventario-conservatoria-1.0-SNAPSHOT.jar
```

### Sem Maven (Compilação manual):
```bash
javac -d out src/main/java/pt/conservatoria/*.java
java -cp out pt.conservatoria.InventarioConservatoria
```

## 📚 Documentação
Consulte a pasta `docs/` para obter mais detalhes sobre a arquitetura, regras e como contribuir.
