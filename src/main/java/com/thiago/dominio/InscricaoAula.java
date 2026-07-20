package com.thiago.dominio;

import com.thiago.dominio.enums.StatusInscricao;

import java.time.LocalDate;

public class InscricaoAula {
    private Long id;
    private Aula aula;
    private Aluno aluno;
    private LocalDate dataInscricao;
    private StatusInscricao statusInscricao;

    public InscricaoAula(Long id, Aula aula, Aluno aluno, LocalDate dataInscricao, StatusInscricao statusInscricao) {
        this.id = id;
        this.aula = aula;
        this.aluno = aluno;
        this.dataInscricao = dataInscricao;
        this.statusInscricao = statusInscricao;
    }

    public InscricaoAula(Long id, Aula aula, Aluno aluno, LocalDate dataInscricao) {
        this.id = id;
        this.aula = aula;
        this.aluno = aluno;
        this.dataInscricao = dataInscricao;
        this.statusInscricao = StatusInscricao.CONFIRMADA;
    }

    public InscricaoAula(Aula aula, Aluno aluno, LocalDate dataInscricao) {
        this.aula = aula;
        this.aluno = aluno;
        this.dataInscricao = dataInscricao;
        this.statusInscricao = StatusInscricao.CONFIRMADA;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "InscricaoAula{" +
                "id=" + id +
                ", aula=" + aula +
                ", aluno=" + aluno +
                ", dataInscricao=" + dataInscricao +
                ", statusInscricao=" + statusInscricao +
                '}';
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public LocalDate getDataInscricao() {
        return dataInscricao;
    }

    public void setDataInscricao(LocalDate dataInscricao) {
        this.dataInscricao = dataInscricao;
    }

    public StatusInscricao getStatusInscricao() {
        return statusInscricao;
    }

    public void setStatusInscricao(StatusInscricao statusInscricao) {
        this.statusInscricao = statusInscricao;
    }
}
