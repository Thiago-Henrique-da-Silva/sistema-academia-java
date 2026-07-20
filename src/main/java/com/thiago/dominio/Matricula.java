package com.thiago.dominio;

import com.thiago.dominio.enums.StatusMatricula;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Matricula {
    private Long id;
    private Aluno aluno;
    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorContratado;
    private StatusMatricula statusMatricula;

    public Matricula(Long id, Aluno aluno, Plano plano, LocalDate dataInicio, LocalDate dataFim, StatusMatricula statusMatricula) {
        this.id = id;
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorContratado = plano.getValorMensal();
        this.statusMatricula = statusMatricula;
    }

    public Matricula(Aluno aluno, Plano plano, LocalDate dataInicio, LocalDate dataFim, BigDecimal valorContratado, StatusMatricula statusMatricula) {
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorContratado = valorContratado;
        this.statusMatricula = statusMatricula;
    }

    public Matricula(Aluno aluno, Plano plano, LocalDate dataInicio, LocalDate dataFim) {
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.valorContratado = plano.getValorMensal();
        this.statusMatricula = StatusMatricula.ATIVA;
    }

    @Override
    public String toString() {
        return "Matricula{" +
                "id=" + id +
                ", aluno=" + aluno +
                ", plano=" + plano +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                ", valorContratado=" + valorContratado +
                ", statusMatricula=" + statusMatricula +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public BigDecimal getValorContratado() {
        return valorContratado;
    }

    public void setValorContratado(BigDecimal valorContratado) {
        this.valorContratado = valorContratado;
    }

    public StatusMatricula getStatusMatricula() {
        return statusMatricula;
    }

    public void setStatusMatricula(StatusMatricula statusMatricula) {
        this.statusMatricula = statusMatricula;
    }
}
