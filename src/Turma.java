import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Turma {
    private String nomeTurma;
    private ArrayList<Aluno> alunos;

    public Turma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
        this.alunos = new ArrayList<>();
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public void adicionarAluno(Aluno aluno) {
        for (Aluno a : alunos) {
            if (a.getMatricula() == aluno.getMatricula()) {
                System.out.println("Erro: Matrícula já existente!");
                return;
            }
        }
        alunos.add(aluno);
        System.out.println("Aluno adicionado com sucesso!");
    }

    public void listarAlunos() {
        if (alunos.isEmpty()) {
            System.out.println("Não há alunos nesta turma.");
            return;
        }

        System.out.println("=== ALUNOS DA TURMA " + nomeTurma.toUpperCase() + " ===");
        for (int i = 0; i < alunos.size(); i++) {
            alunos.get(i).exibirInfo();
        }
    }

    public Aluno buscarAlunoPorMatricula(int matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula() == matricula) {
                return aluno;
            }
        }
        return null;
    }

    public ArrayList<Aluno> buscarAlunoPorNome(String nome) {
        ArrayList<Aluno> encontrados = new ArrayList<>();
        for (Aluno aluno : alunos) {
            if (aluno.getNome().toLowerCase().contains(nome.toLowerCase())) {
                encontrados.add(aluno);
            }
        }
        return encontrados;
    }

    public void removerAluno(int matricula) {
        Aluno aluno = buscarAlunoPorMatricula(matricula);
        if (aluno != null) {
            alunos.remove(aluno);
            System.out.println("Aluno removido com sucesso!");
        } else {
            System.out.println("Matrícula não encontrada!");
        }
    }

    public double calcularMediaTurma() {
        if (alunos.isEmpty()) {
            return 0.0;
        }

        double soma = 0;
        for (Aluno aluno : alunos) {
            soma += aluno.getNota();
        }
        return soma / alunos.size();
    }
    public void ordenarPorNome() {
        Collections.sort(alunos, Comparator.comparing(Aluno::getNome));
        System.out.println("Alunos ordenados por nome!");
    }

    public void ordenarPorNota() {
        Collections.sort(alunos, Comparator.comparingDouble(Aluno::getNota).reversed());
        System.out.println("Alunos ordenados por nota!");
    }

    public Aluno getMaiorNota() {
        return alunos.stream().max(Comparator.comparingDouble(Aluno::getNota)).orElse(null);
    }

    public Aluno getMenorNota() {
        return alunos.stream().min(Comparator.comparingDouble(Aluno::getNota)).orElse(null);
    }

    public int getQuantidadeAlunos() {
        return alunos.size();
    }
}