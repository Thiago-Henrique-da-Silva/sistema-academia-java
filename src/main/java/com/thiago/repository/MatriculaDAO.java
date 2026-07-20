package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Aluno;
import com.thiago.dominio.Matricula;
import com.thiago.dominio.Plano;
import com.thiago.dominio.enums.StatusMatricula;
import com.thiago.dominio.enums.TipoPlano;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    public static Matricula cadastrarMatricula(Matricula matricula){
        String sql = "INSERT INTO matriculas (aluno_id, plano_id, data_inicio, data_fim, valor_contratado, status) " +
                     "VALUES (?,?,?,?,?,?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, matricula.getAluno().getId());
            stmt.setLong(2, matricula.getPlano().getId());
            stmt.setDate(3, Date.valueOf(matricula.getDataInicio()));
            stmt.setDate(4, Date.valueOf(matricula.getDataFim()));
            stmt.setBigDecimal(5, matricula.getValorContratado());
            stmt.setString(6, matricula.getStatusMatricula().name());
            stmt.executeUpdate();

            try  (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    matricula.setId(rs.getLong(1));
                }
            }

            return matricula;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Matricula> listaMatriculas() {
        String sql = "SELECT a.nome, a.cpf, a.data_nascimento, p.tipo_plano, " +
                     "m.data_inicio, m.data_fim, m.valor_contratado, m.status FROM matriculas AS m " +
                     "JOIN alunos AS a ON m.aluno_id = a.id " +
                     "JOIN planos AS p ON m.plano_id = p.id";
        List<Matricula> matriculas = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                LocalDate dataNascimento = rs.getDate("data_nascimento").toLocalDate();
                Aluno aluno = new Aluno(nome, cpf, dataNascimento);

                TipoPlano tipoPlano = TipoPlano.valueOf(rs.getString("tipo_plano"));
                Plano plano = new Plano(tipoPlano);

                matriculas.add(new Matricula(
                        aluno,
                        plano,
                        rs.getDate("data_inicio").toLocalDate(),
                        rs.getDate("data_fim").toLocalDate(),
                        rs.getBigDecimal("valor_contratado"),
                        StatusMatricula.valueOf(rs.getString("status")))
                );
            }

            return matriculas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void alterarStatus(Matricula matricula) {
        String sql = "UPDATE matriculas SET status = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula.getStatusMatricula().name());
            stmt.setLong(2, matricula.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static boolean alunoJaMatriculado(Aluno aluno){
        String sql = "SELECT * FROM matriculas WHERE aluno_id = ? AND status = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, aluno.getId());
            stmt.setString(2, StatusMatricula.ATIVA.name());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }

            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
