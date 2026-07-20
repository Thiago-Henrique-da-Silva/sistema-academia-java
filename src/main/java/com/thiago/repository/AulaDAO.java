package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Aula;
import com.thiago.dominio.Professor;
import com.thiago.dominio.enums.Especialidade;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AulaDAO {

    public static Aula cadastrarAula(Aula aula){
        String sql = "INSERT INTO aulas(professor_id, nome, data_hora, vagas_totais, vagas_ocupadas) " +
                     "VALUES (?,?,?,?,?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, aula.getProfessor().getId());
            stmt.setString(2, aula.getNome());
            stmt.setTimestamp(3,Timestamp.valueOf(aula.getDataHora()));
            stmt.setInt(4, aula.getVagasTotais());
            stmt.setInt(5, aula.getVagasOcupadas());
            stmt.executeUpdate();

            try  (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    aula.setId(rs.getLong(1));
                }
            }

            return aula;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void atualizarVagas(Aula aula){
        String sql = "UPDATE aulas SET vagas_ocupadas = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, aula.getVagasOcupadas());
            stmt.setLong(2, aula.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Aula> listarAulas(){
        String sql = "SELECT p.id AS idprofessor, p.nome AS pnome, p.cref, p.especialidade, " +
                     "a.id AS idaula, a.nome AS anome, a.data_hora, a.vagas_totais, a.vagas_ocupadas FROM aulas AS a " +
                     "JOIN professores AS p ON a.professor_id = p.id";

        List<Aula> aulas = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {
                Professor professor = new Professor(
                        rs.getLong("idprofessor"),
                        rs.getString("pnome"),
                        rs.getString("cref"),
                        Especialidade.valueOf(rs.getString("especialidade"))
                );

                aulas.add(new Aula(
                        rs.getLong("idaula"),
                        professor,
                        rs.getString("anome"),
                        rs.getTimestamp("data_hora").toLocalDateTime(),
                        rs.getInt("vagas_totais"),
                        rs.getInt("vagas_ocupadas")
                ));
            }

            return aulas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean aulaCadastrada(Aula aula){
        String sql = "SELECT * FROM aulas WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, aula.getId());

            try  (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

            return  false;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
