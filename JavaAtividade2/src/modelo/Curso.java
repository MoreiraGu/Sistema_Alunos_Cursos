package modelo;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private int idcurso;
    private String nome;
    private int cargaHoraria;
    private int limiteAlunos;
    private boolean ativo;
    private List<Aluno> alunos;

    public Curso() {
        this.ativo = true;
        this.alunos = new ArrayList<>();
    }

    public Curso(String nome, int cargaHoraria, int limiteAlunos) {
        setNome(nome);
        setCargaHoraria(cargaHoraria);
        setLimiteAlunos(limiteAlunos);
        this.ativo = true;
        this.alunos = new ArrayList<>();
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome do curso deve ter no mínimo 3 caracteres.");
        }
        this.nome = nome.trim();
    }

    public void setCargaHoraria(int cargaHoraria) {
        if (cargaHoraria < 20) {
            throw new IllegalArgumentException("A carga horária mínima é de 20 horas.");
        }
        this.cargaHoraria = cargaHoraria;
    }

    public void setLimiteAlunos(int limiteAlunos) {
        if (limiteAlunos < 1) {
            throw new IllegalArgumentException("O limite de alunos deve ser no mínimo 1.");
        }
        this.limiteAlunos = limiteAlunos;
    }


    public boolean podeAdicionarAluno() {
        return ativo && alunos.size() < limiteAlunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (!podeAdicionarAluno()) {
            throw new IllegalStateException("Não é possível adicionar aluno: limite atingido ou curso inativo.");
        }
        alunos.add(aluno);
    }

    public void desabilitar() {
        this.ativo = false;
    }

    public void reabilitar() {
        this.ativo = true;
    }

    
    public int getIdcurso() {
        return idcurso;
    }

    public void setIdcurso(int idcurso) {
        this.idcurso = idcurso;
    }

    public String getNome() {
        return nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public int getLimiteAlunos() {
        return limiteAlunos;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public List<Aluno> getAlunos() {
        if (alunos == null) alunos = new ArrayList<>();
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = (alunos != null) ? alunos : new ArrayList<>();
    }
    
    @Override
      public String toString() {
        return nome;
    }
}