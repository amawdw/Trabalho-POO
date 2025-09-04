import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    static Scanner scanf = new Scanner(System.in);
    static ArrayList<Turma> turmas = new ArrayList<>();
    static Turma turmaAtual = null;

        public static void main(String[] args) {
            int opcao;
            do {
                interfaceMenuPrincipal();
                opcao = scanf.nextInt();
                processarOpcao(opcao);
            } while (opcao != 12);
        }



    public static void interfaceMenuPrincipal() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n|==============================================|");
        System.out.println("|               MENU PRINCIPAL                 |");
        System.out.println("|==============================================|");
        System.out.println("|     1-Criar turma     ||  2-Selecionar turma |");
        System.out.println("|==============================================|");
        System.out.println("|   3-Adicionar aluno   ||   4-Listar alunos   |");
        System.out.println("|==============================================|");
        System.out.println("|   5-Buscar matrícula  ||   6-Buscar por nome |");
        System.out.println("|==============================================|");
        System.out.println("|    7-Remover aluno    ||   8-Média da turma  |");
        System.out.println("|==============================================|");
        System.out.println("|   9-Ordenar por nome  || 10-Ordenar por nota |");
        System.out.println("|==============================================|");
        System.out.println("|     11-Relatórios     ||       12-Sair       |");
        System.out.println("|==============================================|");
        System.out.print("Escolha uma opção: ");
    }

    public static int menuPrincipal() {
        interfaceMenuPrincipal();
        return scanf.nextInt();
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                scanf.nextLine();
                System.out.print("Digite o nome da nova turma: ");
                String nomeTurma = scanf.nextLine();
                turmas.add(new Turma(nomeTurma));
                System.out.println("Turma \"" + nomeTurma + "\" criada com sucesso!");
                break;

            case 2:
                if (turmas.isEmpty()) {
                    System.out.println("Nenhuma turma cadastrada ainda.");
                    break;
                }
                System.out.println("\nTurmas disponíveis:");
                for (int i = 0; i < turmas.size(); i++) {
                    System.out.println((i + 1) + " - " + turmas.get(i).getNomeTurma());
                }
                System.out.print("Escolha o número da turma: ");
                int indice = scanf.nextInt();
                if (indice >= 1 && indice <= turmas.size()) {
                    turmaAtual = turmas.get(indice - 1);
                    System.out.println("Turma \"" + turmaAtual.getNomeTurma() + "\" selecionada!");
                } else {
                    System.out.println("Opção inválida.");
                }
                break;

            case 3:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                scanf.nextLine();
                System.out.print("Digite o nome do aluno: ");
                String nome = scanf.nextLine();

                System.out.print("Digite a matrícula do aluno: ");
                int matricula = scanf.nextInt();

                System.out.print("Digite a nota do aluno: ");
                double nota = scanf.nextDouble();

                Aluno novoAluno = new Aluno(nome, matricula, nota);
                turmaAtual.adicionarAluno(novoAluno);
                break;

            case 4:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                turmaAtual.listarAlunos();
                break;

            case 5:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                System.out.print("Digite a matrícula para buscar: ");
                int matriculaBusca = scanf.nextInt();
                Aluno alunoEncontrado = turmaAtual.buscarAlunoPorMatricula(matriculaBusca);
                if (alunoEncontrado != null) {
                    System.out.println("\nAluno encontrado:");
                    alunoEncontrado.exibirInfo();
                } else {
                    System.out.println("Aluno não encontrado!");
                }
                break;

            case 6:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                scanf.nextLine();
                System.out.print("Digite parte do nome para buscar: ");
                String nomeBusca = scanf.nextLine();
                ArrayList<Aluno> encontrados = turmaAtual.buscarAlunoPorNome(nomeBusca);
                if (encontrados.isEmpty()) {
                    System.out.println("Nenhum aluno encontrado.");
                } else {
                    System.out.println("\nAlunos encontrados:");
                    for (int i = 0; i < encontrados.size(); i++) {
                        encontrados.get(i).exibirInfo();
                    }
                }
                break;

            case 7:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                System.out.print("Digite a matrícula do aluno a ser removido: ");
                int matriculaRemover = scanf.nextInt();
                turmaAtual.removerAluno(matriculaRemover);
                break;

            case 8:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                double media = turmaAtual.calcularMediaTurma();
                System.out.println("Média da turma: " + String.format("%.2f", media));
                break;

            case 9:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                turmaAtual.ordenarPorNome();
                break;

            case 10:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                turmaAtual.ordenarPorNota();
                break;

            case 11:
                if (turmaAtual == null) {
                    System.out.println("Selecione uma turma primeiro (opção 2).");
                    break;
                }
                System.out.println("Quantidade de alunos: " + turmaAtual.getQuantidadeAlunos());
                Aluno maior = turmaAtual.getMaiorNota();
                Aluno menor = turmaAtual.getMenorNota();
                if (maior != null) {
                    System.out.println("\nAluno com MAIOR nota:");
                    maior.exibirInfo();
                }
                if (menor != null) {
                    System.out.println("\nAluno com MENOR nota:");
                    menor.exibirInfo();
                }
                break;

            case 12:
                System.out.println("Saindo do sistema...");
                break;

            default:
                System.out.println("Opção inválida! Tente novamente.");
        }
    }
        }

