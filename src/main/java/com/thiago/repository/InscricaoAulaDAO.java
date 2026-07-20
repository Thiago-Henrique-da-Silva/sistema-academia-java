package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Aluno;
import com.thiago.dominio.Aula;
import com.thiago.dominio.InscricaoAula;
import com.thiago.dominio.Professor;
import com.thiago.dominio.enums.StatusInscricao;
import com.thiago.dominio.enums.StatusMatricula;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InscricaoAulaDAO {

    public static InscricaoAula inscreverAula(InscricaoAula inscricaoAula){
        String sql = "INSERT INTO inscricoes_aula(aula_id, aluno_id, data_inscricao, status) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection connn = Conexao.getConnection();
             PreparedStatement stmt = connn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, inscricaoAula.getAula().getId());
            stmt.setLong(2, inscricaoAula.getAluno().getId());
            stmt.setDate(3, Date.valueOf(inscricaoAula.getDataInscricao()));
            stmt.setString(4, inscricaoAula.getStatusInscricao().name());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    inscricaoAula.setId(rs.getLong(1));
                }
            }

            return inscricaoAula;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void atualizarStatusInscricaoAula(InscricaoAula inscricaoAula){
        String sql = "UPDATE inscricoes_aula SET status = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, inscricaoAula.getStatusInscricao().name());
            stmt.setLong(2, inscricaoAula.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean existeInscricaoAula(InscricaoAula inscricaoAula){
        String sql = "SELECT * FROM inscricoes_aula WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, inscricaoAula.getId());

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

    public static List<InscricaoAula> listarInscricaoAulas(){
        String sql = "SELECT p.nome AS pnome, au.id AS idaula, au.nome AS aunome, au.data_hora, " +
                     "al.id AS idaluno, al.nome AS alnome, al.cpf, i.id AS idinscricao, i.data_inscricao, i.status FROM inscricoes_aula AS i " +
                     "JOIN aulas AS au ON i.aula_id = au.id " +
                     "JOIN alunos AS al ON i.aluno_id = al.id " +
                     "JOIN professores AS p ON au.professor_id = p.id";

        List<InscricaoAula> inscricaoAulas = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while(rs.next()){
                Professor professor = new Professor(rs.getString("pnome"));

                Aula aula = new Aula(
                        rs.getLong("idaula"),
                        professor,
                        rs.getString("aunome"),
                        rs.getTimestamp("data_hora").toLocalDateTime()
                );

                Aluno aluno = new Aluno(
                        rs.getLong("idaluno"),
                        rs.getString("alnome"),
                        rs.getString("cpf")
                );

                inscricaoAulas.add(new InscricaoAula(
                        rs.getLong("idinscricao"),
                        aula,
                        aluno,
                        rs.getDate("data_inscricao").toLocalDate(),
                        StatusInscricao.valueOf(rs.getString("status"))
                ));
            }
            return inscricaoAulas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
