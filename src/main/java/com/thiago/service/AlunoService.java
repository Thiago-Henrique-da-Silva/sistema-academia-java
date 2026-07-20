package com.thiago.service;

import com.thiago.dominio.Aluno;
import com.thiago.exception.*;
import com.thiago.repository.AlunoDAO;

import java.time.LocalDate;
import java.util.List;

public class AlunoService {

    public static Aluno cadastrarAluno(String nome, String cpf, LocalDate dataNascimento){
        if (AlunoDAO.cpfExiste(cpf)) {
            throw new AlunoJaCadastradoException("Este Aluno já está cadastado.");
        }

        if (!dataNascimento.isBefore(LocalDate.now())) {
            throw new DataNascimentoInvalidaException("Data de nascimento inválida.");
        }

        Aluno aluno = new Aluno(nome, cpf, dataNascimento);
        return AlunoDAO.cadastrarAluno(aluno);
    }

    public static Aluno buscarAlunoCPF(String cpf){
        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("cpf invalido.");
        }

        Aluno aluno = AlunoDAO.buscarAlunoCPF(cpf);

        if (aluno == null) {
            throw new AlunoInvalidoException("Aluno não encontrado.");
        }

        return aluno;
    }

    public static void removerAluno(Aluno aluno){
        if (!AlunoDAO.alunoExiste(aluno)) {
            throw new AlunoInvalidoException("Aluno não cadastrado.");
        }

        AlunoDAO.removerAluno(aluno);
    }

    public static List<Aluno> listarAlunos(){
        List<Aluno> alunos = AlunoDAO.listarAlunos();

        if (alunos.isEmpty()) {
            throw new ListaVaziaException("Lista de alunos vazia");
        }

        return alunos;
    }
}
