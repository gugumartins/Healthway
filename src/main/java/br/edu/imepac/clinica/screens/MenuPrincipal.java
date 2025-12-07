package br.edu.imepac.clinica.screens;

import br.edu.imepac.clinica.screens.TelaListagemPessoas;

import javax.swing.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Sistema Clínica - Menu Principal");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 2, 10, 10)); // Grade de 2x2

        // Botão para Gestão de Pessoas
        JButton btnPessoas = new JButton("Gestão de Pessoas");
        btnPessoas.addActionListener(MenuPrincipal::actionPerformed);

        // Botão para Agendamento
        JButton btnAgendamento = new JButton("Agendamento");
        btnAgendamento.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Abrir tela de agendamento...");
        });

        // Botão Sair
        JButton btnSair = new JButton("Sair");
        btnSair.addActionListener(e -> System.exit(0));

        add(btnPessoas);
        add(btnAgendamento);
        add(btnSair);
    }

    private static void actionPerformed(ActionEvent e) {
        // Abre a tela de listagem ou cadastro
        new TelaListagemPessoas().setVisible(true);
    }
}
