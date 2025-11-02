package dao;

import factory.ConnectionFactory;
import modelo.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    public void salvar(Curso curso) throws SQLException {
        String sql = "INSERT INTO curso (nome, carga_horaria, limite_alunos, ativo) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, curso.getNome());
            stmt.setInt(2, curso.getCargaHoraria());
            stmt.setInt(3, curso.getLimiteAlunos());
            stmt.setBoolean(4, curso.isAtivo());
            stmt.executeUpdate();
        }
    }

    public void atualizar(Curso curso) throws SQLException {
        String sql = "UPDATE curso SET nome = ?, carga_horaria = ?, limite_alunos = ?, ativo = ? WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, curso.getNome());
            stmt.setInt(2, curso.getCargaHoraria());
            stmt.setInt(3, curso.getLimiteAlunos());
            stmt.setBoolean(4, curso.isAtivo());
            stmt.setInt(5, curso.getIdcurso());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Curso> listarTodos() throws SQLException {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso";
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Curso c = new Curso();
                c.setIdcurso(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setCargaHoraria(rs.getInt("carga_horaria"));
                c.setLimiteAlunos(rs.getInt("limite_alunos"));
                c.setAtivo(rs.getBoolean("ativo"));
                cursos.add(c);
            }
        }
        return cursos;
    }

    public Curso buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM curso WHERE nome LIKE ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Curso c = new Curso();
                c.setIdcurso(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setCargaHoraria(rs.getInt("carga_horaria"));
                c.setLimiteAlunos(rs.getInt("limite_alunos"));
                c.setAtivo(rs.getBoolean("ativo"));
                return c;
            }
        }
        return null;
    }
    
    public Curso buscarPorId(int id) throws SQLException {
    String sql = "SELECT * FROM curso WHERE id = ?";
    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            Curso curso = new Curso();
            curso.setIdcurso(rs.getInt("id"));
            curso.setNome(rs.getString("nome"));
            curso.setCargaHoraria(rs.getInt("carga_horaria"));
            curso.setLimiteAlunos(rs.getInt("limite_alunos"));
            curso.setAtivo(rs.getBoolean("ativo"));
            return curso;
        } else {
            return null; 
        }
    }
    }
}
