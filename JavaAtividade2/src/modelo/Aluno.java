package modelo;

import java.time.LocalDate;
import java.time.Period;

public class Aluno {
    private int idaluno; // Renomeado para idaluno para consistência com o banco
    private String nome;
    private String cpf;
    private String email;
    private LocalDate dataNascimento;
    private boolean ativo;
    private Curso curso; // Referência ao objeto Curso
    private int idCurso; // Mantido para mapeamento direto com o banco, mas preferencialmente usar 'curso'

    public Aluno() {
        this.ativo = true;
    }

    public Aluno(String nome, String cpf, String email, LocalDate dataNascimento, Curso curso) {
        setNome(nome);
        setCpf(cpf);
        setEmail(email);
        setDataNascimento(dataNascimento);
        setCurso(curso); // Define o objeto Curso
        this.ativo = true;
    }

    // ---------- Validações e Setters ----------
    public void setNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome do aluno deve ter no mínimo 3 caracteres.");
        }
        this.nome = nome.trim();
    }

    public void setCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}")) { // Validação de 11 dígitos numéricos
            throw new IllegalArgumentException("CPF inválido. Deve conter 11 dígitos numéricos.");
        }
        // Uma validação de CPF mais robusta (algoritmo) pode ser adicionada aqui.
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        // Regex para validação de e-mail (mais robusto)
        if (email == null || !email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
            throw new IllegalArgumentException("Email inválido. Ex: usuario@dominio.com");
        }
        this.email = email;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento obrigatória.");
        }
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        if (idade < 16) {
            throw new IllegalArgumentException("O aluno deve ter no mínimo 16 anos na data do cadastro.");
        }
        this.dataNascimento = dataNascimento;
    }
    
    public void setCurso(Curso curso) {
        if (curso == null) {
            throw new IllegalArgumentException("O aluno deve estar associado a um curso.");
        }
        this.curso = curso;
        this.idCurso = curso.getIdcurso(); // Garante que o idCurso seja atualizado junto com o objeto Curso
    }

    // ---------- Ações ----------
    public void desabilitar() {
        this.ativo = false;
    }

    public void reabilitar() {
        this.ativo = true;
    }

    // ---------- Getters e Setters ----------
    public int getIdaluno() { // Alterado para getIdaluno
        return idaluno;
    }

    public void setIdaluno(int idaluno) { // Alterado para setIdaluno
        this.idaluno = idaluno;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Curso getCurso() { // Retorna o objeto Curso
        return curso;
    }

    // Este getter/setter é apenas para compatibilidade com o DAO que usa id_curso diretamente
    // Idealmente, o DAO deveria trabalhar com o objeto Curso também.
    public int getIdCurso() { 
        return idCurso;
    }

    public void setIdCurso(int idCurso) { // Apenas para leitura/escrita do banco
        this.idCurso = idCurso;
    }
    
    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}

