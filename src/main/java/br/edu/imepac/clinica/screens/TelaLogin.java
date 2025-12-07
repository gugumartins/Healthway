package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    // Componentes que podem ser necessários fora do construtor
    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JButton botaoLogin;

    public TelaLogin() {
        // 1. Configuração da Janela (JFrame)
        super("Clínica Médica - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null); // Centraliza a janela na tela

        // O container principal usará BorderLayout
        setLayout(new BorderLayout());

        // 2. Criação do Painel Central (para campos e botões)
        // Usamos GridLayout para organizar Rótulos e Campos em 2 colunas
        JPanel painelCampos = new JPanel(new GridLayout(3, 2, 10, 10));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // Margem interna

        // Criação dos componentes
        campoUsuario = new JTextField(15);
        campoSenha = new JPasswordField(15);
        botaoLogin = new JButton("Entrar");

        // Adiciona os componentes ao painelCampos
        painelCampos.add(new JLabel("Usuário:"));
        painelCampos.add(campoUsuario);
        painelCampos.add(new JLabel("Senha:"));
        painelCampos.add(campoSenha);

        // Espaço vazio para alinhar o botão
        painelCampos.add(new JLabel());
        painelCampos.add(botaoLogin);

        // Adiciona o painelCampos ao CENTRO do JFrame
        add(painelCampos, BorderLayout.CENTER);

        // 3. Adiciona Ação ao Botão
        botaoLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lógica de autenticação
                String usuario = campoUsuario.getText();
                String senha = new String(campoSenha.getPassword());

                if (usuario.equals("admin") && senha.equals("123")) {
                    JOptionPane.showMessageDialog(TelaLogin.this,
                            "Login bem-sucedido!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    // Aqui você chamaria o seu MainMenu
                    // MainMenuForm menu = new MainMenuForm();
                    // menu.setVisible(true);
                    dispose(); // Fecha a tela de login
                } else {
                    JOptionPane.showMessageDialog(TelaLogin.this,
                            "Usuário ou senha inválidos.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Empacota os componentes para garantir que todos os tamanhos preferidos sejam respeitados
        pack();
    }

    // Método principal para iniciar a aplicação
    public static void main(String[] args) {
        // Garantir que a GUI seja executada na Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}