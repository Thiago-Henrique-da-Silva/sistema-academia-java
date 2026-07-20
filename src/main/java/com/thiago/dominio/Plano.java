package com.thiago.dominio;

import com.thiago.dominio.enums.TipoPlano;

import java.math.BigDecimal;

public class Plano {
    private Long id;
    private TipoPlano tipoPlano;
    private BigDecimal valorMensal;

    public Plano(Long id, TipoPlano tipoPlano, BigDecimal valorMensal) {
        this.id = id;
        this.tipoPlano = tipoPlano;
        this.valorMensal = valorMensal;
    }

    public Plano(TipoPlano tipoPlano, BigDecimal valorMensal) {
        this.tipoPlano = tipoPlano;
        this.valorMensal = valorMensal;
    }

    public Plano(TipoPlano tipoPlano) {
        this.tipoPlano = tipoPlano;
    }

    @Override
    public String toString() {
        return "Plano{" +
                "id=" + id +
                ", tipoPlano=" + tipoPlano +
                ", valorMensal=" + valorMensal +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoPlano getTipoPlano() {
        return tipoPlano;
    }

    public void setTipoPlano(TipoPlano tipoPlano) {
        this.tipoPlano = tipoPlano;
    }

    public BigDecimal getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(BigDecimal valorMensal) {
        this.valorMensal = valorMensal;
    }
}
