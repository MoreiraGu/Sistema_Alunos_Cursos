package dao;

import factory.ConnectionFactory;
import modelo.Aluno;
import modelo.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {


    private Aluno buildAlunoFromResultSet(ResultSet rs) throws SQLException {
        Aluno a = new Aluno();
        a.setIdaluno(rs.getInt("id"));
        a.setCpf(rs.getString("cpf"));
        a.setNome(rs.getString("nome"));
        a.setEmail(rs.getString("email"));
        a.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
        a.setAtivo(rs.getBoolean("ativo"));
        

        Curso curso = new Curso();
        curso.setIdcurso(rs.getInt("idCurso"));            
        curso.setNome(rs.getString("nome_curso"));
        curso.setCargaHoraria(rs.getInt("carga_horaria"));
        curso.setLimiteAlunos(rs.getInt("limite_alunos"));
        curso.setAtivo(rs.getBoolean("curso_ativo"));
        a.setCurso(curso);
        
        return a;
    }

    public void salvar(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (nome, cpf, email, data_nascimento, ativo, idCurso) VALUES (?, ?, ?, ?, ?, ?)"; 
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setDate(4, Date.valueOf(aluno.getDataNascimento()));
            stmt.setBoolean(5, aluno.isAtivo());
            if (aluno.getCurso() != null) {
                stmt.setInt(6, aluno.getCurso().getIdcurso());
            } else {
                stmt.setNull(6, Types.INTEGER);
            }
            
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                aluno.setIdaluno(rs.getInt(1));
            }
        }
    }

    public void atualizar(Aluno aluno) throws SQLException {
        String sql = "UPDATE aluno SET nome = ?, cpf = ?, email = ?, data_nascimento = ?, ativo = ?, idCurso = ? WHERE id = ?"; 
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setString(3, aluno.getEmail());
            stmt.setDate(4, Date.valueOf(aluno.getDataNascimento()));
            stmt.setBoolean(5, aluno.isAtivo());
            if (aluno.getCurso() != null) {
                stmt.setInt(6, aluno.getCurso().getIdcurso());
            } else {
                stmt.setNull(6, Types.INTEGER);
            }
            stmt.setInt(7, aluno.getIdaluno());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM aluno WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    public Aluno buscarPorId(int id) throws SQLException {
        Aluno aluno = null;
        String sql = "SELECT a.*, c.nome AS nome_curso, c.carga_horaria, c.limite_alunos, c.ativo AS curso_ativo " +
                     "FROM aluno a LEFT JOIN curso c ON a.idCurso = c.id WHERE a.id = ?"; 
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                aluno = buildAlunoFromResultSet(rs);
            }
        }
        return aluno;
    }

    public Aluno buscarPorCpf(String cpf) throws SQLException {
        Aluno aluno = null;
        String sql = "SELECT a.*, c.nome AS nome_curso, c.carga_horaria, c.limite_alunos, c.ativo AS curso_ativo " +
                     "FROM aluno a LEFT JOIN curso c ON a.idCurso = c.id WHERE a.cpf = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                aluno = buildAlunoFromResultSet(rs);
            }
        }
        return aluno;
    }
    
    public List<Aluno> buscarPorCpfOuNome(String filtro) throws SQLException {
    List<Aluno> alunos = new ArrayList<>();
    String sql = "SELECT a.*, c.nome AS nome_curso, c.carga_horaria, c.limite_alunos, c.ativo AS curso_ativo " +
                 "FROM aluno a LEFT JOIN curso c ON a.idCurso = c.id " +
                 "WHERE a.cpf LIKE ? OR a.nome LIKE ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        String filtroLike = filtro + "%";  
        stmt.setString(1, filtroLike);
        stmt.setString(2, filtroLike);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            alunos.add(buildAlunoFromResultSet(rs));
        }
    }
    return alunos;
}

public List<Aluno> listarTodos(boolean mostrarInativos) throws SQLException {
    List<Aluno> alunos = new ArrayList<>();
    String sql = "SELECT a.*, c.nome AS nome_curso, c.carga_horaria, c.limite_alunos, c.ativo AS curso_ativo " +
                 "FROM aluno a LEFT JOIN curso c ON a.idCurso = c.id";
    if (!mostrarInativos) {
        sql += " WHERE a.ativo = TRUE";
    }

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            alunos.add(buildAlunoFromResultSet(rs)); 
        }
    }
    return alunos;
}
public List<Curso> listarApenasAtivos() throws SQLException {
    List<Curso> cursos = new ArrayList<>();
    String sql = "SELECT * FROM curso WHERE ativo = true";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Curso curso = new Curso();
            curso.setIdcurso(rs.getInt("id"));
            curso.setNome(rs.getString("nome"));
            curso.setCargaHoraria(rs.getInt("carga_horaria"));
            curso.setLimiteAlunos(rs.getInt("limite_alunos"));
            curso.setAtivo(rs.getBoolean("ativo"));
            cursos.add(curso);
        }
    }
    return cursos;
}


    public List<Aluno> listarPorCurso(int idCurso) throws SQLException {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT a.*, c.nome AS nome_curso, c.carga_horaria, c.limite_alunos, c.ativo AS curso_ativo " +
                     "FROM aluno a LEFT JOIN curso c ON a.idCurso = c.id WHERE a.idCurso = ?"; // corrigido
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCurso);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                alunos.add(buildAlunoFromResultSet(rs));
            }
        }
        return alunos;
    }

public boolean podeAdicionarAlunoAoCurso(int idCurso) throws SQLException {
    String sqlCount = "SELECT COUNT(*) FROM aluno WHERE idCurso = ? AND ativo = TRUE";
    String sqlLimite = "SELECT limite_alunos FROM curso WHERE id = ?";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmtCount = conn.prepareStatement(sqlCount);
         PreparedStatement stmtLimite = conn.prepareStatement(sqlLimite)) {

        stmtCount.setInt(1, idCurso);
        ResultSet rsCount = stmtCount.executeQuery();
        int qtdAlunos = 0;
        if (rsCount.next()) {
            qtdAlunos = rsCount.getInt(1);
        }

        stmtLimite.setInt(1, idCurso);
        ResultSet rsLimite = stmtLimite.executeQuery();
        int limite = 0;
        if (rsLimite.next()) {
            limite = rsLimite.getInt(1);
        }

        return qtdAlunos < limite;
    }
}

public List<Aluno> buscarPorCurso(int idCurso, boolean mostrarInativos) throws SQLException {
    List<Aluno> alunos = new ArrayList<>();
    String sql = "SELECT * FROM aluno WHERE idCurso = ?";
    if (!mostrarInativos) {
        sql += " AND ativo = TRUE";
    }

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, idCurso);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            alunos.add(mapearAluno(rs));
        }
    }
    return alunos;
}

private Aluno mapearAluno(ResultSet rs) throws SQLException {
    Aluno aluno = new Aluno();
    aluno.setIdaluno(rs.getInt("id"));
    aluno.setNome(rs.getString("nome"));
    aluno.setCpf(rs.getString("cpf"));
    aluno.setEmail(rs.getString("email"));
    Date dataNasc = rs.getDate("data_nascimento");
    if (dataNasc != null) {
        aluno.setDataNascimento(dataNasc.toLocalDate());
    }
    aluno.setAtivo(rs.getBoolean("ativo"));

    Curso curso = new Curso();
    curso.setIdcurso(rs.getInt("idCurso"));
    aluno.setCurso(curso);

    return aluno;
}


public List<Aluno> listarAlunosAtivosPorCurso(int idCurso) throws SQLException {
    List<Aluno> lista = new ArrayList<>();
    String sql = "SELECT * FROM aluno WHERE idCurso = ? AND ativo = true";
    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, idCurso);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setCpf(rs.getString("cpf"));
                aluno.setNome(rs.getString("nome"));
                aluno.setEmail(rs.getString("email"));
                Date dataNasc = rs.getDate("data_nascimento");
                if (dataNasc != null) {
                    aluno.setDataNascimento(dataNasc.toLocalDate());
                }
                lista.add(aluno);
            }
        }
    }
    return lista;
}

public List<Aluno> listarAlunosInativosPorCurso(int idCurso) throws SQLException {
    List<Aluno> lista = new ArrayList<>();
    String sql = "SELECT * FROM aluno WHERE idCurso = ? AND ativo = false"; 
    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, idCurso);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setCpf(rs.getString("cpf"));
                aluno.setNome(rs.getString("nome"));
                aluno.setEmail(rs.getString("email"));
                Date dataNasc = rs.getDate("data_nascimento");
                if (dataNasc != null) {
                    aluno.setDataNascimento(dataNasc.toLocalDate());
                }
                lista.add(aluno);
            }
        }
    }
    return lista;
}

public List<Aluno> buscarAlunosDeCursosAtivos() throws SQLException {
    List<Aluno> lista = new ArrayList<>();
    String sql = "SELECT a.* FROM aluno a JOIN curso c ON a.idCurso = c.id WHERE c.ativo = 1";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Aluno aluno = new Aluno();
            aluno.setIdaluno(rs.getInt("id"));
            aluno.setNome(rs.getString("nome"));
            aluno.setCpf(rs.getString("cpf"));
            aluno.setEmail(rs.getString("email"));
            aluno.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
            aluno.setAtivo(rs.getBoolean("ativo"));
            aluno.setIdCurso(rs.getInt("idCurso"));
            lista.add(aluno);
        }
    }
    return lista;
}

}