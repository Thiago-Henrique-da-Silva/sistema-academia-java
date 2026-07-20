package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Plano;
import com.thiago.dominio.enums.TipoPlano;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlanoDAO {

    public static Plano cadastraPlano(Plano plano){
        String sql = "INSERT INTO planos(tipo_plano, valor_mensal) VALUES (?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, plano.getTipoPlano().name());
            stmt.setBigDecimal(2, plano.getValorMensal());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    plano.setId(rs.getLong(1));
                }
            }
            return plano;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void mudarValorMensal(Plano plano){
        String sql = "UPDATE planos SET valor_mensal = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBigDecimal(1, plano.getValorMensal());
            stmt.setLong(2, plano.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean planoExiste(Plano plano){
        String sql = "SELECT * FROM planos WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, plano.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return true;
                }

                return  false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
