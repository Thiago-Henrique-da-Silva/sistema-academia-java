package com.thiago.service;

import com.thiago.dominio.Aluno;
import com.thiago.dominio.Matricula;
import com.thiago.dominio.Plano;
import com.thiago.dominio.enums.StatusMatricula;
import com.thiago.exception.*;
import com.thiago.repository.AlunoDAO;
import com.thiago.repository.MatriculaDAO;
import com.thiago.repository.PlanoDAO;

import java.time.LocalDate;
import java.util.List;

public class MatriculaService {

    public static Matricula cadastrarMatricula(Aluno aluno, Plano plano, LocalDate dataInicio, LocalDate dataFim) {
        if (dataFim.isBefore(dataInicio) || dataInicio.isEqual(dataFim)) {
            throw new IllegalArgumentException("A data final deve ser posterior a data inicial.");
        }

        if (!AlunoDAO.alunoExiste(aluno)) {
            throw  new AlunoInvalidoException("Aluno não cadastrado.");
        }

        if (!PlanoDAO.planoExiste(plano)) {
            throw new PlanoInvalidoException("Plano não cadastrado.");
        }

        if (MatriculaDAO.alunoJaMatriculado(aluno)) {
            throw new AlunoJaCadastradoException("Este aluno já está com uma matricula ATIVA.");
        }

        Matricula matricula = new Matricula(aluno, plano, dataInicio, dataFim);
        return MatriculaDAO.cadastrarMatricula(matricula);
    }

    public static void alterarStatus(Matricula matricula, StatusMatricula novoStatusMatricula) {
        if (novoStatusMatricula == matricula.getStatusMatricula()) {
            throw new StatusInvalidoException("Esta matricula já possui esse status.");
        }

        matricula.setStatusMatricula(novoStatusMatricula);
        MatriculaDAO.alterarStatus(matricula);
    }

    public static List<Matricula> listarMatriculas() {
        List<Matricula> matriculas = MatriculaDAO.listaMatriculas();

        if (matriculas.isEmpty()){
            throw new ListaVaziaException("Lista de matriculas vazia.");
        }

        return matriculas;
    }
}
