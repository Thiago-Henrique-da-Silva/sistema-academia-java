package com.thiago.main;

import com.thiago.dominio.*;
import com.thiago.dominio.enums.Especialidade;
import com.thiago.dominio.enums.FormaPagamento;
import com.thiago.dominio.enums.TipoPlano;
import com.thiago.exception.AlunoJaCadastradoException;
import com.thiago.exception.CrefInvalidaException;
import com.thiago.exception.DataNascimentoInvalidaException;
import com.thiago.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // cadastrando plano
        Plano planoMensal = PlanoService.cadastrarPlano(TipoPlano.MENSAL, new BigDecimal("40.00"));
        System.out.println("plano " + planoMensal + " cadastrado com sucesso");
        Plano planoTrimestral = PlanoService.cadastrarPlano(TipoPlano.TRIMESTRAL, new BigDecimal("300.00"));
        System.out.println("plano " + planoTrimestral + " cadastrado com sucesso");
        Plano planoAnual = PlanoService.cadastrarPlano(TipoPlano.ANUAL, new BigDecimal("540.00"));
        System.out.println("plano " + planoAnual + " cadastrado com sucesso");

        // alterando valor do plano
        PlanoService.atualizarPlano(planoMensal, new BigDecimal("60.00"));
        System.out.println("o " + planoMensal + " foi atualizado para o valor de " + planoMensal.getValorMensal());

        // cadastrar aluno (datas de nascimento no passado)
        Aluno aluno1 = AlunoService.cadastrarAluno("Marcos Vinicius", "24532876598", LocalDate.of(2000, 8, 1));
        System.out.println("Aluno " + aluno1 + " cadastrado com sucesso");
        Aluno aluno2 = AlunoService.cadastrarAluno("Joice Martins", "24532882467", LocalDate.of(1998, 8, 2));
        System.out.println("Aluno  " + aluno2 + " cadastrado com sucesso");
        Aluno aluno3 = AlunoService.cadastrarAluno("Vitor Rodrigues", "27354103985", LocalDate.of(2001, 8, 3));
        System.out.println("Aluno " + aluno3 + " cadastrado com sucesso");
        Aluno alunoTeste = AlunoService.cadastrarAluno("joao", "15784235982", LocalDate.of(2001, 8, 4));

        // validação de aluno ja cadastrado
        try {
            Aluno aluno4 = AlunoService.cadastrarAluno("Marcos Vinicius", "24532876598", LocalDate.of(2000, 7, 15));
            System.out.println("Aluno " + aluno4 + " cadastrado com sucesso");
        } catch (AlunoJaCadastradoException | DataNascimentoInvalidaException e) {
            System.out.println(e.getMessage());
        }

        // buscar aluno
        Aluno alunoEncontrado = AlunoService.buscarAlunoCPF("15784235982");
        System.out.println("aluno encontrado: " + alunoEncontrado);

        // remover aluno
        AlunoService.removerAluno(alunoEncontrado);
        System.out.println("aluno " + alunoEncontrado + " removido com sucesso");

        // listar alunos
        List<Aluno> alunos = AlunoService.listarAlunos();
        System.out.println("LISTA DE ALUNOS:");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
            System.out.println("---------------");
        }

        // cadastrando professor
        Professor professor1 = ProfessorService.cadastrarProfessor("Julio Cesar", "001234-G/MG", Especialidade.MUSCULACAO);
        System.out.println("professor " + professor1 + " cadastrado com sucesso");
        Professor professor2 = ProfessorService.cadastrarProfessor("Ana Maria", "004321-G/MG", Especialidade.LUTAS);
        System.out.println("professor " + professor2 + " cadastrado com sucesso");
        Professor professor3 = ProfessorService.cadastrarProfessor("Maria Luiza", "008465-G/MG", Especialidade.NATACAO);
        System.out.println("professor " + professor3 + " cadastrado com sucesso");
        Professor professorTeste = ProfessorService.cadastrarProfessor("marcos", "012933-G/MG", Especialidade.NATACAO);

        // buscar professor pela cref
        Professor professorEncontrado = ProfessorService.buscarProfessorCref("012933-G/MG");
        System.out.println("professor encontrado: " + professorEncontrado);

        // validação de professor não encontrado
        try {
            Professor professorEncontrado1 = ProfessorService.buscarProfessorCref("009999-G/MG");
            System.out.println("professor encontrado: " + professorEncontrado1);
        } catch (CrefInvalidaException e) {
            System.out.println(e.getMessage());
        }

        // remover professor
        ProfessorService.removerProfessor(professorEncontrado);
        System.out.println("professor " + professorEncontrado + " removido com sucesso");

        // listar professores
        List<Professor> professores = ProfessorService.listarProfessores();
        System.out.println("LISTA DE PROFESSORES");
        for (Professor professor : professores) {
            System.out.println(professor);
            System.out.println("---------------");
        }

        // realizar matricula
        Matricula matricula1 = MatriculaService.cadastrarMatricula(aluno1, planoMensal, LocalDate.of(2026, 8, 2),
                LocalDate.of(2027, 8, 2));
        System.out.println("Matricula do aluno " + aluno1.getNome() + " realizada com sucesso");

        Matricula matricula2 = MatriculaService.cadastrarMatricula(aluno2, planoTrimestral, LocalDate.of(2026, 8, 3),
                LocalDate.of(2027, 8, 3));
        System.out.println("Matricula do aluno " + aluno2.getNome() + " realizada com sucesso");

        Matricula matricula3 = MatriculaService.cadastrarMatricula(aluno3, planoAnual, LocalDate.of(2026, 8, 4),
                LocalDate.of(2027, 8, 4));
        System.out.println("Matricula do aluno " + aluno3.getNome() + " realizada com sucesso");

        // lista de matriculas
        List<Matricula> listaDeMatriculas = MatriculaService.listarMatriculas();
        System.out.println("LISTA DE MATRICULAS");
        for (Matricula matricula : listaDeMatriculas) {
            System.out.println(matricula);
            System.out.println("--------------");
        }

        // cadastrar aula
        Aula aulaMusculacao = AulaService.cadastrarAula(professor1, "Treino superiores",
                LocalDateTime.of(2026, 8, 15, 20, 30), 20);
        System.out.println("Aula " + aulaMusculacao + " cadastrado com sucesso");

        Aula aulaLuta = AulaService.cadastrarAula(professor2, "Treino de bloqueios",
                LocalDateTime.of(2026, 8, 16, 21, 30), 20);
        System.out.println("Aula " + aulaLuta + " cadastrado com sucesso");

        Aula aulaNatacao = AulaService.cadastrarAula(professor3, "Mergulho",
                LocalDateTime.of(2026, 8, 17, 22, 30), 20);
        System.out.println("Aula " + aulaNatacao + " cadastrado com sucesso");

        // listar todas as aulas
        List<Aula> listaDeAulas = AulaService.listaraulas();
        System.out.println("LISTA DE AULAS");
        for (Aula aula : listaDeAulas) {
            System.out.println(aula);
            System.out.println("----------");
        }

        // realizando inscrição
        InscricaoAula inscricao1 = InscricaoAulaService.inscrever(aulaLuta, aluno1, LocalDate.now());
        System.out.println("inscrição do aluno " + aluno1.getNome() + " na aula '" + aulaLuta.getNome() + "' realizada com sucesso.");

        InscricaoAula inscricao2 = InscricaoAulaService.inscrever(aulaMusculacao, aluno2, LocalDate.now());
        System.out.println("inscrição do aluno " + aluno2.getNome() + " na aula '" + aulaMusculacao.getNome() + "' realizada com sucesso.");

        InscricaoAula inscricao3 = InscricaoAulaService.inscrever(aulaNatacao, aluno3, LocalDate.now());
        System.out.println("inscrição do aluno " + aluno3.getNome() + " na aula '" + aulaNatacao.getNome() + "' realizada com sucesso.");

        // listar inscrições
        List<InscricaoAula> inscricoes = InscricaoAulaService.listarInscricoes();
        for (InscricaoAula inscricao : inscricoes) {
            System.out.println(inscricao);
            System.out.println("-------------");
        }

        // registro de pagamentos
        Pagamento pagamento1 = PagamentoService.registrarPagamento(matricula1, FormaPagamento.PIX, LocalDate.now(), "julho");
        System.out.println("Pagamento da matricula do aluno " + matricula1.getAluno().getNome() + " realizado com sucesso.");
        Pagamento pagamento2 = PagamentoService.registrarPagamento(matricula2, FormaPagamento.DEBITO, LocalDate.now(), "julho");
        System.out.println("Pagamento da matricula do aluno " + matricula2.getAluno().getNome() + " realizado com sucesso.");
        Pagamento pagamento3 = PagamentoService.registrarPagamento(matricula3, FormaPagamento.PIX, LocalDate.now(), "julho");
        System.out.println("Pagamento da matricula do aluno " + matricula3.getAluno().getNome() + " realizado com sucesso.");
    }
}