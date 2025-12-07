package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;

public class TelaListagemPessoas extends JFrame {

    public TelaListagemPessoas() {
        super("Listagem de Pessoas");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Colunas
        String[] colunas = {"ID", "Nome", "CPF", "Telefone"};

        // IMPORTANTE: Use aspas duplas " " para textos, nunca aspas simples ' '
        Object[][] dados = {
                {"1", "Maria Silva", "123.456.789-00", "(34) 99999-9999"},
                {"2", "João Souza", "111.222.333-44", "(34) 98888-8888"},
                {"3", "Ana Clara", "555.666.777-88", "(11) 97777-7777"}
        };

        JTable tabela = new JTable(dados, colunas);
        JScrollPane scrollPane = new JScrollPane(tabela);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotoes = new JPanel();
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());

        panelBotoes.add(btnFechar);
        add(panelBotoes, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaListagemPessoas().setVisible(true);
        });
    }
} // <--- Esta chave fecha a Classe. Não apague ela!