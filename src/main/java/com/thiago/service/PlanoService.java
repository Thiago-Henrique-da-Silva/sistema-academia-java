package com.thiago.service;

import com.thiago.dominio.Plano;
import com.thiago.dominio.enums.TipoPlano;
import com.thiago.repository.PlanoDAO;

import java.math.BigDecimal;

public class PlanoService {

    public static Plano cadastrarPlano(TipoPlano tipoPlano, BigDecimal valorMensal) {
        if (valorMensal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor invalido.");
        }

        Plano plano = new Plano(tipoPlano, valorMensal);
        return PlanoDAO.cadastraPlano(plano);
    }

    public static void atualizarPlano(Plano plano, BigDecimal novoValorMensal) {
        if (novoValorMensal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor invalido.");
        }

        plano.setValorMensal(novoValorMensal);
        PlanoDAO.mudarValorMensal(plano);
    }
}