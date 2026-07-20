package com.thiago.service;

import com.thiago.dominio.Aluno;
import com.thiago.dominio.Aula;
import com.thiago.dominio.InscricaoAula;
import com.thiago.dominio.enums.StatusInscricao;
import com.thiago.exception.AlunoInvalidoException;
import com.thiago.exception.AulaInvalidaException;
import com.thiago.exception.InscricaoInvalidaException;
import com.thiago.exception.ListaVaziaException;
import com.thiago.repository.AlunoDAO;
import com.thiago.repository.AulaDAO;
import com.thiago.repository.InscricaoAulaDAO;

import java.time.LocalDate;
import java.util.List;

public class InscricaoAulaService {

    public static InscricaoAula inscrever(Aula aula, Aluno aluno, LocalDate dataInscricao){
        if (!AulaDAO.aulaCadastrada(aula)){
            throw new AulaInvalidaException("Aula não encontrada.");
        }

        if (!AlunoDAO.alunoExiste(aluno)){
            throw new AlunoInvalidoException("Aluno não encontrado.");
        }

        if (dataInscricao == null || dataInscricao.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Data inscrição invalida.");
        }

        InscricaoAula inscricaoAula = new InscricaoAula(aula, aluno, dataInscricao);
        AulaService.atualizarVagasMais(aula);
        return InscricaoAulaDAO.inscreverAula(inscricaoAula);
    }

    public static void cancelarInscricao(InscricaoAula inscricaoAula){
        if (inscricaoAula == null){
            throw new IllegalArgumentException("Inscricao invalida.");
        }

        if (!InscricaoAulaDAO.existeInscricaoAula(inscricaoAula)){
            throw new InscricaoInvalidaException("Inscrição não encontrada.");
        }

        if (inscricaoAula.getStatusInscricao().equals(StatusInscricao.CANCELADA)){
            throw new InscricaoInvalidaException("Esta inscrição ja foi cancelada.");
        }

        inscricaoAula.setStatusInscricao(StatusInscricao.CANCELADA);
        InscricaoAulaDAO.atualizarStatusInscricaoAula(inscricaoAula);
    }

    public static List<InscricaoAula> listarInscricoes() {
        List<InscricaoAula> inscricoes = InscricaoAulaDAO.listarInscricaoAulas();

        if (inscricoes.isEmpty()) {
            throw new ListaVaziaException("Lista de inscricoes vazia");
        }

        return inscricoes;
    }
}