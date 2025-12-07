package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaAtendimentoMedico extends JFrame {

    private JTextArea txtAnamnese;
    private JTextArea txtExameFisico;
    private JTextArea txtDiagnostico;
    private JTextArea txtPrescricao;
    private JLabel lblDadosPaciente;

    public TelaAtendimentoMedico(String nomePaciente, String idConsulta) {
        super("Atendimento Clínico - " + nomePaciente);
        setSize(800, 600); // Maior, para acomodar mais texto
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- 2. Cabeçalho com Dados do Paciente (NORTH) ---
        JPanel painelCabecalho = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblDadosPaciente = new JLabel(
                "<html><b>Paciente:</b> " + nomePaciente + " | <b>Consulta:</b> " + idConsulta +
                        " | <b>Status:</b> Em Andamento</html>"
        );
        lblDadosPaciente.setFont(new Font("SansSerif", Font.BOLD, 14));
        painelCabecalho.add(lblDadosPaciente);
        painelCabecalho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(painelCabecalho, BorderLayout.NORTH);

        // --- 3. Painel Central de Anotações (CENTER) ---
        JTabbedPane tabbedPane = new JTabbedPane();

        // 3a. Anamnese (Histórico e Queixa Principal)
        txtAnamnese = new JTextArea();
        JScrollPane scrollAnamnese = new JScrollPane(txtAnamnese);
        tabbedPane.addTab("Anamnese / Queixa", scrollAnamnese);

        // 3b. Exame Físico
        txtExameFisico = new JTextArea();
        JScrollPane scrollExameFisico = new JScrollPane(txtExameFisico);
        tabbedPane.addTab("Exame Físico", scrollExameFisico);

        // 3c. Diagnóstico (CID)
        txtDiagnostico = new JTextArea();
        JScrollPane scrollDiagnostico = new JScrollPane(txtDiagnostico);
        tabbedPane.addTab("Diagnóstico / CID", scrollDiagnostico);

        // 3d. Prescrição / Plano Terapêutico
        txtPrescricao = new JTextArea();
        JScrollPane scrollPrescricao = new JScrollPane(txtPrescricao);
        tabbedPane.addTab("Prescrição / Plano", scrollPrescricao);

        add(tabbedPane, BorderLayout.CENTER);

        // --- 4. Painel de Ações (SOUTH) ---
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnSalvar = new JButton("Salvar Atendimento");
        JButton btnFinalizar = new JButton("Finalizar e Sair");

        btnSalvar.addActionListener(e -> salvarAtendimento());
        btnFinalizar.addActionListener(e -> finalizarAtendimento());

        painelAcoes.add(btnSalvar);
        painelAcoes.add(btnFinalizar);
        add(painelAcoes, BorderLayout.SOUTH);
    }

    // Método para Salvar o rascunho do atendimento
    private void salvarAtendimento() {
        // TODO: Chamar DAO para salvar o conteúdo dos JTextArea no banco de dados
        JOptionPane.showMessageDialog(this, "Rascunho do atendimento salvo com sucesso.", "Salvo", JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para Finalizar e sair da tela
    private void finalizarAtendimento() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja finalizar o atendimento? Não será possível editar depois.",
                "Confirmar Finalização", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            // TODO: Chamar DAO para salvar e marcar a consulta como CONCLUÍDA
            JOptionPane.showMessageDialog(this, "Atendimento finalizado e registro concluído.", "Finalizado", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    // Método main para teste (Simulando que esta tela é aberta após selecionar um agendamento)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Simulando a abertura da tela para o Paciente "João Souza" e Consulta "ID 45"
            new TelaAtendimentoMedico("João Souza", "45").setVisible(true);
        });
    }
}