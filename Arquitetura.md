# Arquitetura do Sistema

O projeto segue uma estrutura modular simples em Java, focada na separação entre a interface gráfica (`JFrame`, `JList`) e o modelo de dados interno (`Item`).
- **Camada de Apresentação:** Construída sobre Java Swing, utilizando threads seguras (`SwingUtilities.invokeLater`).
- **Camada de Negócio e Persistência:** Gestão em memória através de listas dinâmicas (`ArrayList`) e escrita em disco segura através de fluxos geridos por blocos `try-with-resources`.
