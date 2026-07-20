package com.thiago.dominio;

import com.thiago.dominio.enums.FormaPagamento;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Pagamento {
    private Long id;
    private Matricula matricula;
    private BigDecimal valor;
    private FormaPagamento formaPagamento;
    private LocalDate dataPagamento;
    private String referenciaMes;

    public Pagamento(Long id, Matricula matricula, BigDecimal valor, FormaPagamento formaPagamento, LocalDate dataPagamento, String referenciaMes) {
        this.id = id;
        this.matricula = matricula;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.dataPagamento = dataPagamento;
        this.referenciaMes = Objects.requireNonNull(referenciaMes);
    }

    public Pagamento(Matricula matricula, BigDecimal valor, FormaPagamento formaPagamento, LocalDate dataPagamento, String referenciaMes) {
        this.matricula = matricula;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.dataPagamento = dataPagamento;
        this.referenciaMes = referenciaMes;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "id=" + id +
                ", matricula=" + matricula +
                ", valor=" + valor +
                ", formaPagamento=" + formaPagamento +
                ", dataPagamento=" + dataPagamento +
                ", referenciaMes='" + referenciaMes + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public void setMatricula(Matricula matricula) {
        this.matricula = matricula;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getReferenciaMes() {
        return referenciaMes;
    }

    public void setReferenciaMes(String referenciaMes) {
        this.referenciaMes = referenciaMes;
    }
}
