package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TelaAgendamentoConsulta extends JFrame {

    // Componentes de entrada
    private final JComboBox<String> cmbPaciente;
    private JComboBox<String> cmbMedico;
    private JTextField txtData;
    private JTextField txtHora;
    private JTextArea txtNotas;

    public TelaAgendamentoConsulta() {
        // Configuração básica da Janela
        super("Agendamento de Consulta");
        setSize(500, 400);
        setLocationRelativeTo(null); // Centraliza
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Painel Central do Formulário (CENTRO) ---
        JPanel painelForm = new JPanel(new GridLayout(5, 2, 10, 10));
        painelForm.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Paciente (Simulação de seleção)
        painelForm.add(new JLabel("Paciente:"));
        String[] pacientes = {"Selecione...", "Maria Silva (ID 1)", "João Souza (ID 2)"};
        cmbPaciente = new JComboBox<>(pacientes);
        painelForm.add(cmbPaciente);

        // 2. Médico/Especialidade (Simulação de seleção)
        painelForm.add(new JLabel("Médico/Especialidade:"));
        String[] medicos = {"Selecione...", "Dr. Carlos (Clínico)", "Dra. Ana (Pediatra)"};
        cmbMedico = new JComboBox<>(medicos);
        painelForm.add(cmbMedico);

        // 3. Data (Idealmente usaria um componente de seleção de data, mas usamos JTextField)
        painelForm.add(new JLabel("Data (AAAA-MM-DD):"));
        txtData = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date())); // Sugere a data atual
        painelForm.add(txtData);

        // 4. Hora (Ex: 14:30)
        painelForm.add(new JLabel("Hora (HH:MM):"));
        txtHora = new JTextField("09:00");
        painelForm.add(txtHora);

        // 5. Notas (Usando um JScrollPane para a área de texto)
        painelForm.add(new JLabel("Notas:"));
        txtNotas = new JTextArea(3, 15);
        JScrollPane scrollNotas = new JScrollPane(txtNotas);
        painelForm.add(scrollNotas);

        add(painelForm, BorderLayout.CENTER);

        // --- Painel de Botões (SUL) ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnAgendar = new JButton("Agendar Consulta");
        JButton btnCancelar = new JButton("Cancelar");

        btnAgendar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agendarConsulta();
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        painelBotoes.add(btnAgendar);
        painelBotoes.add(btnCancelar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    // Método para simular a lógica de agendamento
    private void agendarConsulta() {
        String paciente = (String) cmbPaciente.getSelectedItem();
        String medico = (String) cmbMedico.getSelectedItem();
        String data = txtData.getText();
        String hora = txtHora.getText();

        if ("Selecione...".equals(paciente) || "Selecione...".equals(medico) || data.isEmpty() || hora.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos de seleção e data/hora.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ----------------------------------------------------
        // TODO: Aqui você implementará a lógica de agendamento:
        // 1. Validar formato de Data e Hora.
        // 2. Chamar a classe DAO para verificar a disponibilidade do médico.
        // 3. Inserir o novo agendamento na tabela de consultas.
        // ----------------------------------------------------

        String mensagem = String.format(
                "Consulta AGENDADA com sucesso!\nPaciente: %s\nMédico: %s\nData e Hora: %s às %s",
                paciente, medico, data, hora
        );
        JOptionPane.showMessageDialog(this, mensagem, "Agendamento Confirmado", JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }

    // Método main para testar a tela isoladamente
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaAgendamentoConsulta().setVisible(true);
        });
    }
}