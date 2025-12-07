package br.edu.imepac.clinica.screens;

import javax.swing.*;
import java.awt.*;

public class TelaProntuarioPaciente extends JFrame {

    private String cpfPaciente;
    private String nomePaciente;

    public TelaProntuarioPaciente(String nome, String cpf) {
        this.nomePaciente = nome;
        this.cpfPaciente = cpf;

        super("Prontuário Eletrônico: " + nome);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // O container principal é a aba de navegação
        JTabbedPane painelAbas = new JTabbedPane();

        // 1. Aba: Dados Pessoais e Básicos
        painelAbas.addTab("1. Dados Pessoais", criarPainelDadosPessoais());

        // 2. Aba: Histórico de Consultas
        painelAbas.addTab("2. Histórico de Atendimentos", criarPainelHistorico());

        // 3. Aba: Prescrições e Exames
        painelAbas.addTab("3. Prescrições/Exames", criarPainelPrescricoes());

        add(painelAbas, BorderLayout.CENTER);
    }

    // --- Métodos Auxiliares para criar cada Aba ---

    private JPanel criarPainelDadosPessoais() {
        JPanel painel = new JPanel(new GridLayout(5, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(new JLabel("Nome:"));
        painel.add(new JLabel(nomePaciente)); // Exibe o nome

        painel.add(new JLabel("CPF:"));
        painel.add(new JLabel(cpfPaciente)); // Exibe o CPF

        painel.add(new JLabel("Nascimento:"));
        painel.add(new JLabel("01/01/1980")); // TODO: Carregar do banco

        painel.add(new JLabel("Tipo Sanguíneo:"));
        painel.add(new JLabel("A+"));

        // Botão para editar (abriria o TelaCadastroPessoa com dados pré-preenchidos)
        JButton btnEditar = new JButton("Editar Dados Cadastrais");
        painel.add(btnEditar);

        return painel;
    }

    private JPanel criarPainelHistorico() {
        // As colunas devem vir do banco de dados (Data, Médico, Especialidade, Resumo)
        String[] colunas = {"ID", "Data", "Médico", "Resumo", "Ação"};

        // Simulação de dados (aqui entraria sua chamada DAO)
        Object[][] dados = {
                {"25", "05/12/2025", "Dr. Carlos", "Dor de cabeça, receitado Paracetamol.", "VER"},
                {"24", "10/10/2025", "Dra. Ana", "Exame de rotina. Tudo ok.", "VER"}
        };

        JTable tabelaHistorico = new JTable(dados, colunas);

        // Adiciona um listener para o botão "VER" (para abrir a TelaAtendimentoMedico no modo leitura)
        // Isso requer um renderizador de botão na JTable, que é um tópico mais avançado.

        JPanel painel = new JPanel(new BorderLayout());
        painel.add(new JScrollPane(tabelaHistorico), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelPrescricoes() {
        // Exemplo: Prescrições ativas
        String[] colunas = {"Medicamento", "Dosagem", "Início", "Status"};
        Object[][] dados = {
                {"Paracetamol", "500mg, 8/8h", "05/12/2025", "Ativo"},
                {"Dipirona", "500mg, 6/6h", "01/11/2025", "Concluído"}
        };
        JTable tabelaPrescricoes = new JTable(dados, colunas);

        JPanel painel = new JPanel(new BorderLayout());
        painel.add(new JScrollPane(tabelaPrescricoes), BorderLayout.CENTER);
        return painel;
    }


    // Método main para teste
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Abrindo o prontuário de um paciente de teste
            new TelaProntuarioPaciente("Maria Souza", "123.456.789-00").setVisible(true);
        });
    }
}