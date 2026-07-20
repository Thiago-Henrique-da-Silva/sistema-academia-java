package com.thiago.service;

import com.thiago.dominio.Matricula;
import com.thiago.dominio.Pagamento;
import com.thiago.dominio.enums.FormaPagamento;
import com.thiago.repository.MatriculaDAO;
import com.thiago.repository.PagamentoDAO;

import java.time.LocalDate;
import java.util.Date;

public class PagamentoService {

    public static Pagamento registrarPagamento(Matricula matricula, FormaPagamento formaPagamento,
                                               LocalDate dataPagamento, String referenciaMes){
        if (matricula == null){
            throw new IllegalArgumentException("Matricula não encontrada");
        }

        if (formaPagamento == null || dataPagamento == null || referenciaMes == null){
            throw new IllegalArgumentException("Pagamento e mês não podem ser null");
        }

        Pagamento pagamento = new Pagamento(matricula, matricula.getValorContratado(), formaPagamento, dataPagamento, referenciaMes);
        return PagamentoDAO.inserir(pagamento);
    }
}
