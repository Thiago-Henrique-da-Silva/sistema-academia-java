package com.thiago.service;

import com.thiago.dominio.Aula;
import com.thiago.dominio.Professor;
import com.thiago.dominio.enums.Especialidade;
import com.thiago.exception.CrefInvalidaException;
import com.thiago.exception.ListaVaziaException;
import com.thiago.exception.ProfessorInvalidoException;
import com.thiago.exception.ProfessorJaCadastradoException;
import com.thiago.repository.AulaDAO;
import com.thiago.repository.ProfessorDAO;

import java.util.List;

public class ProfessorService {

    public static Professor cadastrarProfessor(String nome, String cref, Especialidade especialidade){
        if (ProfessorDAO.crefExiste(cref)){
            throw new ProfessorJaCadastradoException("Professor ja cadastrado.");
        }

        Professor professor = new Professor(nome, cref, especialidade);
        return ProfessorDAO.cadastrarProfessor(professor);
    }

    public static void removerProfessor(Professor professor){
        if (!ProfessorDAO.professorExiste(professor)) {
            throw new ProfessorInvalidoException("Professor não encontrado.");
        }

        ProfessorDAO.removerProfessor(professor);
    }

    public static Professor buscarProfessorCref(String cref) {
        if (!ProfessorDAO.crefExiste(cref) || cref.isEmpty()){
            throw new CrefInvalidaException("Cref não encontrada.");
        }

        return ProfessorDAO.buscarProfessorCref(cref);
    }

    public static List<Professor> listarProfessores() {
        List<Professor> professores = ProfessorDAO.listarProfessores();

        if (professores.isEmpty()) {
            throw new ListaVaziaException("Lista de professores vazia");
        }

        return professores;
    }
}
