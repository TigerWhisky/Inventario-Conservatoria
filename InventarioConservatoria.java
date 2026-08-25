package pt.conservatoria;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InventarioConservatoria extends JFrame {

    private List<Item> itens = new ArrayList<>();
    private DefaultListModel<Item> listaModel = new DefaultListModel<>();
    private JList<Item> listaItens = new JList<>(listaModel);

    public InventarioConservatoria() {
        super("Inventário da Conservatória");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelEntrada = new JPanel(new GridLayout(5, 2, 8, 8));
        painelEntrada.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JTextField campoNome = new JTextField();
        JComboBox<String> comboCategoria = new JComboBox<>(new String[]{"Móveis", "Informática", "Livros de Registos", "Equipamento Elétrico"});
        JTextField campoData = new JTextField();
        JTextArea campoObservacoes = new JTextArea(3, 20);
        JScrollPane scrollObs = new JScrollPane(campoObservacoes);

        painelEntrada.add(new JLabel("Nome:"));
        painelEntrada.add(campoNome);
        painelEntrada.add(new JLabel("Categoria:"));
        painelEntrada.add(comboCategoria);
        painelEntrada.add(new JLabel("Data de Aquisição (dd/mm/aaaa):"));
        painelEntrada.add(campoData);
        painelEntrada.add(new JLabel("Observações:"));
        painelEntrada.add(scrollObs);

        JButton botaoAdicionar = new JButton("Adicionar Item");
        botaoAdicionar.addActionListener(e -> {
            try {
                String nome = campoNome.getText().trim();
                if (nome.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "O campo do nome não pode estar vazio!", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String categoria = (String) comboCategoria.getSelectedItem();
                SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
                formatoData.setLenient(false);
                Date data = formatoData.parse(campoData.getText().trim());
                String observacoes = campoObservacoes.getText().trim();

                Item novoItem = new Item(nome, categoria, data, observacoes);
                itens.add(novoItem);
                atualizarLista();

                campoNome.setText("");
                campoData.setText("");
                campoObservacoes.setText("");
                JOptionPane.showMessageDialog(this, "Item adicionado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Formato de data inválido! Use o formato dd/MM/yyyy.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelBotao.add(botaoAdicionar);

        JPanel painelNorte = new JPanel(new BorderLayout());
        painelNorte.add(painelEntrada, BorderLayout.CENTER);
        painelNorte.add(painelBotao, BorderLayout.SOUTH);

        add(painelNorte, BorderLayout.NORTH);

        listaItens.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(listaItens);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Itens Registados"));
        add(scrollPane, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuConsultar = new JMenu("Consultar");
        JMenuItem menuItemTodos = new JMenuItem("Todos os Itens");
        JMenuItem menuItemCategoria = new JMenuItem("Por Categoria");
        JMenuItem menuItemItem = new JMenuItem("Item Específico");

        menuItemTodos.addActionListener(e -> exibirItens(itens, "Todos os Itens"));
        menuItemCategoria.addActionListener(e -> {
            String categoria = JOptionPane.showInputDialog(this, "Digite a categoria:");
            if (categoria != null && !categoria.trim().isEmpty()) {
                List<Item> itensFiltrados = new ArrayList<>();
                for (Item item : itens) {
                    if (item.getCategoria().equalsIgnoreCase(categoria.trim())) {
                        itensFiltrados.add(item);
                    }
                }
                exibirItens(itensFiltrados, "Categoria: " + categoria);
            }
        });

        menuItemItem.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog(this, "Digite o nome do item:");
            if (nome != null && !nome.trim().isEmpty()) {
                List<Item> encontrados = new ArrayList<>();
                for (Item item : itens) {
                    if (item.getNome().toLowerCase().contains(nome.trim().toLowerCase())) {
                        encontrados.add(item);
                    }
                }
                if (!encontrados.isEmpty()) {
                    exibirItens(encontrados, "Pesquisa por: " + nome);
                } else {
                    JOptionPane.showMessageDialog(this, "Nenhum item encontrado com esse nome!", "Informação", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        menuConsultar.add(menuItemTodos);
        menuConsultar.add(menuItemCategoria);
        menuConsultar.add(menuItemItem);

        JMenu menuImprimir = new JMenu("Imprimir Ficheiro");
        JMenuItem menuItemImprimirTodos = new JMenuItem("Todos os Itens");
        JMenuItem menuItemImprimirCategoria = new JMenuItem("Por Categoria");

        menuItemImprimirTodos.addActionListener(e -> imprimirItens(itens, "inventario_geral.txt"));
        menuItemImprimirCategoria.addActionListener(e -> {
            String categoria = JOptionPane.showInputDialog(this, "Digite a categoria a exportar:");
            if (categoria != null && !categoria.trim().isEmpty()) {
                List<Item> itensFiltrados = new ArrayList<>();
                for (Item item : itens) {
                    if (item.getCategoria().equalsIgnoreCase(categoria.trim())) {
                        itensFiltrados.add(item);
                    }
                }
                imprimirItens(itensFiltrados, "inventario_" + categoria.toLowerCase().replaceAll("\s+", "_") + ".txt");
            }
        });

        menuImprimir.add(menuItemImprimirTodos);
        menuImprimir.add(menuItemImprimirCategoria);

        menuBar.add(menuConsultar);
        menuBar.add(menuImprimir);
        setJMenuBar(menuBar);

        JPopupMenu popupPrincipal = new JPopupMenu();
        JMenuItem menuExcluirPrincipal = new JMenuItem("Excluir Item");
        menuExcluirPrincipal.addActionListener(e -> {
            Item selecionado = listaItens.getSelectedValue();
            if (selecionado != null) {
                int resposta = JOptionPane.showConfirmDialog(this, "Tem a certeza que pretende eliminar este item?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    itens.remove(selecionado);
                    atualizarLista();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecione um item da lista.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        popupPrincipal.add(menuExcluirPrincipal);
        listaItens.setComponentPopupMenu(popupPrincipal);

        setVisible(true);
    }

    private void atualizarLista() {
        listaModel.removeAllElements();
        for (Item item : itens) {
            listaModel.addElement(item);
        }
    }

    private void exibirItens(List<Item> itensExibicao, String titulo) {
        JFrame janelaExibicao = new JFrame("Consulta - " + titulo);
        janelaExibicao.setSize(650, 450);
        janelaExibicao.setLocationRelativeTo(this);
        
        DefaultListModel<Item> modelExibicao = new DefaultListModel<>();
        JList<Item> listaExibicao = new JList<>(modelExibicao);

        for (Item item : itensExibicao) {
            modelExibicao.addElement(item);
        }

        JScrollPane scrollPaneExibicao = new JScrollPane(listaExibicao);
        janelaExibicao.add(scrollPaneExibicao, BorderLayout.CENTER);

        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem menuItemExcluir = new JMenuItem("Excluir Item");

        menuItemExcluir.addActionListener(e -> {
            Item itemSelecionado = listaExibicao.getSelectedValue();
            if (itemSelecionado != null) {
                int resposta = JOptionPane.showConfirmDialog(janelaExibicao, "Tem a certeza que pretende eliminar este item?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    itens.remove(itemSelecionado);
                    atualizarLista();
                    modelExibicao.removeElement(itemSelecionado);
                }
            }
        });

        popupMenu.add(menuItemExcluir);
        listaExibicao.setComponentPopupMenu(popupMenu);

        janelaExibicao.setVisible(true);
    }

    private void imprimirItens(List<Item> itensImpressao, String nomeFicheiro) {
        if (itensImpressao.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não existem itens para imprimir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try (BufferedWriter escritor = Files.newBufferedWriter(Paths.get(nomeFicheiro), StandardCharsets.UTF_8)) {
            escritor.write("=== INVENTÁRIO DA CONSERVATÓRIA ===\n");
            for (Item item : itensImpressao) {
                escritor.write(item.toString() + "\n");
            }
            JOptionPane.showMessageDialog(this, "Inventário impresso com sucesso para '" + nomeFicheiro + "'!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao imprimir inventário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventarioConservatoria::new);
    }

    private static class Item {
        private String nome;
        private String categoria;
        private Date dataAquisicao;
        private String observacoes;

        public Item(String nome, String categoria, Date dataAquisicao, String observacoes) {
            this.nome = nome;
            this.categoria = categoria;
            this.dataAquisicao = dataAquisicao;
            this.observacoes = observacoes;
        }

        public String getNome() {
            return nome;
        }

        public String getCategoria() {
            return categoria;
        }

        public Date getDataAquisicao() {
            return dataAquisicao;
        }

        public String getObservacoes() {
            return observacoes;
        }

        @Override
        public String toString() {
            SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
            String obsStr = (observacoes == null || observacoes.trim().isEmpty()) ? "Sem observações" : observacoes;
            return "Nome: " + nome + " | Categoria: " + categoria + " | Data: " + formatoData.format(dataAquisicao) + " | Obs: " + obsStr;
        }
    }
}
