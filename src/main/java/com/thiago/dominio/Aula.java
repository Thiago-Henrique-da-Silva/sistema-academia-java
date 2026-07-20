package com.thiago.dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class Aula {
    private Long id;
    private Professor professor;
    private String nome;
    private LocalDateTime dataHora;
    private int vagasTotais;
    private int vagasOcupadas;

    public Aula(Long id, Professor professor, String nome, LocalDateTime dataHora, int vagasTotais) {
        this.id = id;
        this.professor = professor;
        this.nome = Objects.requireNonNull(nome);
        this.dataHora = dataHora;
        this.vagasTotais = vagasTotais;
        this.vagasOcupadas = 0;
    }

    public Aula(Long id, Professor professor, String nome, LocalDateTime dataHora, int vagasTotais, int vagasOcupadas) {
        this.id = id;
        this.professor = professor;
        this.nome = nome;
        this.dataHora = dataHora;
        this.vagasTotais = vagasTotais;
        this.vagasOcupadas = vagasOcupadas;
    }

    public Aula(Professor professor, String nome, LocalDateTime dataHora, int vagasTotais) {
        this.professor = professor;
        this.nome = nome;
        this.dataHora = dataHora;
        this.vagasTotais = vagasTotais;
        this.vagasOcupadas = 0;
    }

    public Aula(Long id, Professor professor, String nome, LocalDateTime dataHora) {
        this.id = id;
        this.professor = professor;
        this.nome = nome;
        this.dataHora = dataHora;
    }

    @Override
    public String toString() {
        return "Aula{" +
                "id=" + id +
                ", professor=" + professor +
                ", nome='" + nome + '\'' +
                ", dataHora=" + dataHora +
                ", vagasTotais=" + vagasTotais +
                ", vagasOcupadas=" + vagasOcupadas +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public int getVagasTotais() {
        return vagasTotais;
    }

    public void setVagasTotais(int vagasTotais) {
        this.vagasTotais = vagasTotais;
    }

    public int getVagasOcupadas() {
        return vagasOcupadas;
    }

    public void setVagasOcupadas(int vagasOcupadas) {
        this.vagasOcupadas = vagasOcupadas;
    }
}
