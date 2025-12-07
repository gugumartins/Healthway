package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;

// AGORA HERDA DE JPanel
public class TelaListagemPessoas extends JPanel {

    // Referências necessárias para trocar de tela
    private JPanel painelPrincipal;
    private CardLayout cardLayout;
    private final static String CHAVE_CADASTRO = "CADASTRO_PESSOAS"; // Chave definida no MenuPrincipal

    // O Construtor recebe as referências do MenuPrincipal
    public TelaListagemPessoas(JPanel painelPrincipal, CardLayout cardLayout) {
        this.painelPrincipal = painelPrincipal;
        this.cardLayout = cardLayout;

        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("LISTAGEM DE PESSOAS CADASTRADAS", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(titulo, BorderLayout.NORTH);

        // --- Código da Tabela (simplificado) ---
        String[] colunas = {"ID", "Nome", "CPF", "Telefone"};
        Object[][] dados = {
                {"1", "Maria Silva", "123.456.789-00", "(34) 99999-9999"},
                {"2", "João Souza", "111.222.333-44", "(34) 98888-8888"}
        };
        JTable tabela = new JTable(dados, colunas);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // --- Botões ---
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNovo = new JButton("Novo Cadastro");

        // AÇÃO: Troca a tela usando o CardLayout injetado
        btnNovo.addActionListener(e -> {
            cardLayout.show(painelPrincipal, CHAVE_CADASTRO);
        });

        panelBotoes.add(btnNovo);
        add(panelBotoes, BorderLayout.SOUTH);
    }

    public TelaListagemPessoas() {

    }
}