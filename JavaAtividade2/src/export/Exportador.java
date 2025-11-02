package export;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import modelo.Aluno;

public class Exportador {

    public static void exportarAlunosPorCurso(String nomeCurso, List<Aluno> alunos) {
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Escolha a pasta para salvar o relatório");
        seletor.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int escolha = seletor.showSaveDialog(null);

        if (escolha == JFileChooser.APPROVE_OPTION) {
            File pasta = seletor.getSelectedFile();
            String nomeArquivo = "relatório_alunos_" + nomeCurso.replaceAll("\\s+", "_") + ".txt";
            File arquivoDestino = new File(pasta, nomeArquivo);

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivoDestino))) {
                bw.write("Relatório de Alunos do Curso: " + nomeCurso);
                bw.newLine();
                bw.write("---------------------------------------------------");
                bw.newLine();
                bw.write(String.format("%-15s %-30s %-20s %-15s", "CPF", "Nome", "Email", "Data Nasc."));
                bw.newLine();
                bw.write("---------------------------------------------------");
                bw.newLine();

                for (Aluno a : alunos) {
                    String dataNascimentoStr = "N/D";
                    if (a.getDataNascimento() != null) {
                        dataNascimentoStr = a.getDataNascimento().toString();
                    }
                    bw.write(String.format("%-15s %-30s %-20s %-15s",
                            a.getCpf(), a.getNome(), a.getEmail(), dataNascimentoStr));
                    bw.newLine();
                }

                bw.flush();

                JOptionPane.showMessageDialog(null, "Relatório salvo em:\n" + arquivoDestino.getAbsolutePath());

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Erro ao exportar o relatório:\n" + e.getMessage());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Exportação cancelada pelo usuário.");
        }
    }
}