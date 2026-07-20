package com.thiago.service;

import com.thiago.dominio.Aluno;
import com.thiago.dominio.Aula;
import com.thiago.dominio.Professor;
import com.thiago.exception.ListaVaziaException;
import com.thiago.exception.MaximoVagasException;
import com.thiago.exception.ProfessorInvalidoException;
import com.thiago.repository.AlunoDAO;
import com.thiago.repository.AulaDAO;
import com.thiago.repository.ProfessorDAO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class AulaService {

    public static Aula cadastrarAula(Professor professor, String nome, LocalDateTime dataHora, int vagasTotais) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome invalido.");
        }

        if (!ProfessorDAO.professorExiste(professor)) {
            throw new ProfessorInvalidoException("Professor não encontrado.");
        }

        if (dataHora == null) {
            throw new IllegalArgumentException("Data ou hora invalida.");
        }

        if (vagasTotais <= 0) {
            throw new IllegalArgumentException("Vagas total deve ser positivo.");
        }

        Aula aula = new Aula(professor, nome, dataHora, vagasTotais);
        return AulaDAO.cadastrarAula(aula);
    }

    public static void atualizarVagasMais(Aula aula) {
        if (aula.getVagasOcupadas() >= aula.getVagasTotais()) {
            throw new MaximoVagasException("Limite maximo de vagas excedido.");
        }

        aula.setVagasOcupadas(aula.getVagasOcupadas() + 1);
        AulaDAO.atualizarVagas(aula);
    }

    public static void atualizarVagasMenos(Aula aula) {
        if (aula.getVagasOcupadas() <= 0) {
            throw new IllegalArgumentException("Vagas ocupadas não pode ser negativo.");
        }

        aula.setVagasOcupadas(aula.getVagasOcupadas() - 1);
        AulaDAO.atualizarVagas(aula);
    }

    public static List<Aula> listaraulas() {
        List<Aula> aulas = AulaDAO.listarAulas();

        if (aulas.isEmpty()) {
            throw new ListaVaziaException("Lista aulas vazia");
        }

        return aulas;
    }
}
