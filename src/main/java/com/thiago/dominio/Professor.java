package com.thiago.dominio;

import com.thiago.dominio.enums.Especialidade;

import java.util.Objects;

public class Professor {
    private Long id;
    private String nome;
    private String cref;
    private Especialidade especialidade;

    public Professor(Long id, String nome, String cref, Especialidade especialidade) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.cref = Objects.requireNonNull(cref);
        this.especialidade = especialidade;
    }

    public Professor(String nome, String cref, Especialidade especialidade) {
        this.nome = nome;
        this.cref = cref;
        this.especialidade = especialidade;
    }

    public Professor(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cref='" + cref + '\'' +
                ", especialidade=" + especialidade +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCref() {
        return cref;
    }

    public void setCref(String cref) {
        this.cref = cref;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }
}
