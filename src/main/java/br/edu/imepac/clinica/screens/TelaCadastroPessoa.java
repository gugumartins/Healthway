package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaCadastroPessoa extends JFrame {

    // 1. Declarar campos como variáveis de instância para acessá-los na ação do botão
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JTextField txtEndereco;

    public TelaCadastroPessoa() {
        // Configuração básica da Janela
        super("Cadastro de Pessoa");
        setSize(450, 300); // Tamanho ajustado para o formulário
        setLocationRelativeTo(null); // Centraliza
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha apenas esta janela

        // Usamos BorderLayout para o FRAME e colocamos o formulário no CENTRO
        setLayout(new BorderLayout());

        // 2. Criação do Painel do Formulário
        // GridLayout(Número de linhas, Número de colunas, Espaçamento horizontal, Espaçamento vertical)
        // 5 Linhas: Nome, CPF, Telefone, Endereço, Botões
        JPanel painelForm = new JPanel(new GridLayout(5, 2, 10, 10));

        // Adiciona uma margem/padding ao redor do formulário
        painelForm.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 3. Adicionar Rótulos e Campos de Texto

        // Nome
        painelForm.add(new JLabel("Nome Completo:"));
        txtNome = new JTextField();
        painelForm.add(txtNome);

        // CPF
        painelForm.add(new JLabel("CPF:"));
        txtCpf = new JTextField();
        painelForm.add(txtCpf);

        // Telefone
        painelForm.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        painelForm.add(txtTelefone);

        // Endereço (Novo Campo)
        painelForm.add(new JLabel("Endereço:"));
        txtEndereco = new JTextField();
        painelForm.add(txtEndereco);

        // 4. Criação do Painel de Botões (colocaremos no sul do BorderLayout)
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnSalvar = new JButton("Salvar Cadastro");
        JButton btnCancelar = new JButton("Cancelar");

        // 5. Adicionar Ações aos Botões
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarDados();
            }
        });

        btnCancelar.addActionListener(e -> dispose()); // Fecha a janela

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        // 6. Adicionar Painéis ao Frame Principal
        add(painelForm, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        pack(); // Ajusta o tamanho do frame para o conteúdo
    }

    // Método para simular a lógica de salvar os dados
    private void salvarDados() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String telefone = txtTelefone.getText();
        String endereco = txtEndereco.getText();

        // ----------------------------------------------------
        // TODO: Aqui você implementará a lógica de PERSISTÊNCIA:
        // 1. Validar se os campos estão preenchidos.
        // 2. Chamar a classe DAO para inserir os dados no banco.
        // ----------------------------------------------------

        String mensagem = String.format(
                "Dados salvos com sucesso!\nNome: %s\nCPF: %s\nTel: %s",
                nome, cpf, telefone
        );
        JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        // Opcional: fechar a tela após salvar
        dispose();
    }

    // Método main para testar a tela isoladamente
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaCadastroPessoa().setVisible(true);
        });
    }
}
