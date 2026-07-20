package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Pagamento;

import java.sql.*;

public class PagamentoDAO {

    public static Pagamento inserir(Pagamento pagamento){
        String sql = "INSERT INTO pagamentos (matricula_id, valor, forma_pagamento, data_pagamento, referencia_mes)" +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, pagamento.getMatricula().getId());
            stmt.setBigDecimal(2, pagamento.getValor());
            stmt.setString(3, pagamento.getFormaPagamento().name());
            stmt.setDate(4, Date.valueOf(pagamento.getDataPagamento()));
            stmt.setString(5, pagamento.getReferenciaMes());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pagamento.setId(rs.getLong(1));
                }
            }

            return pagamento;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
