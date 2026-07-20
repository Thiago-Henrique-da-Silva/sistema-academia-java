package com.thiago.repository;

import com.thiago.connection.Conexao;
import com.thiago.dominio.Aluno;
import com.thiago.dominio.Professor;
import com.thiago.dominio.enums.Especialidade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public static Professor cadastrarProfessor(Professor professor){
        String sql = "INSERT INTO professores (nome, cref, especialidade) VALUES (?,?,?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getCref());
            stmt.setString(3, professor.getEspecialidade().name());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    professor.setId(rs.getLong(1));
                }
            }

            return professor;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void removerProfessor(Professor professor){
        String sql = "DELETE FROM professores WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, professor.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Professor buscarProfessorCref(String cref){
        String sql = "SELECT * FROM professores WHERE cref = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cref);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Professor(
                            rs.getLong("id"),
                            rs.getString("nome"),
                            rs.getString("cref"),
                            Especialidade.valueOf(rs.getString("especialidade"))
                    );
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Professor> listarProfessores(){
        String sql = "SELECT * FROM professores";
        List<Professor> professores = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {
                professores.add(new Professor(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("cref"),
                        Especialidade.valueOf(rs.getString("especialidade"))
                ));
            }

            return professores;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean crefExiste(String cref){
        String sql = "SELECT * FROM professores WHERE cref = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cref);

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

    public static boolean professorExiste(Professor professor){
        String sql = "SELECT * FROM professores WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, professor.getId());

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
