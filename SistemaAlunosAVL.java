import java.util.Scanner;

// 1. Classe que representa um Aluno
class Aluno {
    int matricula;
    String nome;
    String curso;
    double nota1;
    double nota2;
    double mediaFinal;

    public Aluno(int matricula, String nome, String curso, double nota1, double nota2) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("A matricula deve ser um numero positivo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome nao pode ser vazio.");
        }
        if (curso == null || curso.trim().isEmpty()) {
            throw new IllegalArgumentException("O curso nao pode ser vazio.");
        }
        if (nota1 < 0.0 || nota1 > 10.0 || nota2 < 0.0 || nota2 > 10.0) {
            throw new IllegalArgumentException("As notas devem estar entre 0.0 e 10.0.");
        }
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.mediaFinal = (nota1 + nota2) / 2.0; // Cálculo automático da média final
    }

    @Override
    public String toString() {
        return "Matricula: " + matricula + 
               " | Nome: " + nome + 
               " | Curso: " + curso + 
               " | Nota 1: " + nota1 + 
               " | Nota 2: " + nota2 + 
               " | Media Final: " + mediaFinal;
    }
}

// 2. Classe que representa os nós da Árvore AVL
class NoAVL {
    Aluno aluno;
    int chave; // Matrícula é a chave principal
    NoAVL esquerdo, direito;
    int altura;

    public NoAVL(Aluno aluno) {
        this.aluno = aluno;
        this.chave = aluno.matricula;
        this.altura = 1;
    }
}

// 3. Implementação completa da Árvore AVL
class ArvoreAVL {
    private NoAVL raiz;
    private int totalAlunos = 0;

    // Retorna a altura de um nó de forma segura
    private int obterAltura(NoAVL no) {
        return (no == null) ? 0 : no.altura;
    }

    // Calcula o Fator de Balanceamento de um nó
    private int obterFatorBalanceamento(NoAVL no) {
        return (no == null) ? 0 : obterAltura(no.esquerdo) - obterAltura(no.direito);
    }

    // Rotação Simples à Direita
    private NoAVL rotacaoDireita(NoAVL y) {
        NoAVL x = y.esquerdo;
        NoAVL T2 = x.direito;

        x.direito = y;
        y.esquerdo = T2;

        y.altura = Math.max(obterAltura(y.esquerdo), obterAltura(y.direito)) + 1;
        x.altura = Math.max(obterAltura(x.esquerdo), obterAltura(x.direito)) + 1;

        return x;
    }

    // Rotação Simples à Esquerda
    private NoAVL rotacaoEsquerda(NoAVL x) {
        NoAVL y = x.direito;
        NoAVL T2 = y.esquerdo;

        y.esquerdo = x;
        x.direito = T2;

        x.altura = Math.max(obterAltura(x.esquerdo), obterAltura(x.direito)) + 1;
        y.altura = Math.max(obterAltura(y.esquerdo), obterAltura(y.direito)) + 1;

        return y;
    }

    // 4. Operação de Inserção Pública
    public boolean inserir(Aluno aluno) {
        try {
            raiz = inserirRecursivo(raiz, aluno);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    private NoAVL inserirRecursivo(NoAVL no, Aluno aluno) {
        if (no == null) {
            totalAlunos++;
            return new NoAVL(aluno);
        }

        if (aluno.matricula < no.chave) {
            no.esquerdo = inserirRecursivo(no.esquerdo, aluno);
        } else if (aluno.matricula > no.chave) {
            no.direito = inserirRecursivo(no.direito, aluno);
        } else {
            throw new IllegalArgumentException("Erro: Ja existe um aluno cadastrado com a matricula " + aluno.matricula);
        }

        // Atualiza a altura do nó pai
        no.altura = 1 + Math.max(obterAltura(no.esquerdo), obterAltura(no.direito));

        // Obtém o fator de balanceamento para verificar desequilíbrios
        int fb = obterFatorBalanceamento(no);

        // Caso 1: Rotação Simples à Direita (S-D)
        if (fb > 1 && aluno.matricula < no.esquerdo.chave) {
            return  rotacaoDireita(no);
        }

        // Caso 2: Rotação Simples à Esquerda (S-E)
        if (fb < -1 && aluno.matricula > no.direito.chave) {
            return rotacaoEsquerda(no);
        }

        // Caso 3: Rotação Dupla Esquerda-Direita (D-ED)
        if (fb > 1 && aluno.matricula > no.esquerdo.chave) {
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            return  rotacaoDireita(no);
        }

        // Caso 4: Rotação Dupla Direita-Esquerda (D-DE)
        if (fb < -1 && aluno.matricula < no.direito.chave) {
            no.direito =  rotacaoDireita(no.direito);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    // 5. Operação de Busca
    public Aluno buscar(int matricula) {
        NoAVL resultado = buscarRecursivo(raiz, matricula);
        return (resultado != null) ? resultado.aluno : null;
    }

    private NoAVL buscarRecursivo(NoAVL no, int matricula) {
        if (no == null || no.chave == matricula) {
            return no;
        }
        if (matricula < no.chave) {
            return buscarRecursivo(no.esquerdo, matricula);
        }
        return buscarRecursivo(no.direito, matricula);
    }

    // 6. Percurso Em Ordem para Listagem
    public void listarEmOrdem() {
        if (raiz == null) {
            System.out.println("Nenhum aluno cadastrado no sistema.");
            return;
        }
        listarEmOrdemRecursivo(raiz);
    }

    private void listarEmOrdemRecursivo(NoAVL no) {
        if (no != null) {
            listarEmOrdemRecursivo(no.esquerdo);
            System.out.println(no.aluno);
            listarEmOrdemRecursivo(no.direito);
        }
    }

    // 4. Média Geral da Turma (calculada de forma dinâmica e stateless)
    public double calcularMediaGeral() {
        if (totalAlunos == 0) return 0.0;
        return obterSomaMedias(raiz) / totalAlunos;
    }

    private double obterSomaMedias(NoAVL no) {
        if (no == null) return 0.0;
        return obterSomaMedias(no.esquerdo) + no.aluno.mediaFinal + obterSomaMedias(no.direito);
    }
}

// 7. Menu Interativo Principal
public class SistemaAlunosAVL {
    public static void main(String[] args) {
        ArvoreAVL mapaAlunos = new ArvoreAVL();
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(java.util.Locale.US);
        int opcao = 0;

        // Carga inicial automatizada com os dados de teste fornecidos pelo PDF
        mapaAlunos.inserir(new Aluno(2024005, "Ana Souza", "Sistemas de Informacao", 8.0, 9.0));
        mapaAlunos.inserir(new Aluno(2024002, "Bruno Lima", "Ciencia da Computacao", 7.0, 6.5));
        mapaAlunos.inserir(new Aluno(2024008, "Carla Mendes", "Engenharia de Software", 9.5, 8.5));
        mapaAlunos.inserir(new Aluno(2024001, "Diego Alves", "Sistemas de Informacao", 6.0, 7.0));
        mapaAlunos.inserir(new Aluno(2024004, "Fernanda Rocha", "Ciencia da Computacao", 10.0, 9.0));

        System.out.println("--- Sistema de Consulta de Alunos (Carga Inicial Carregada) ---");

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Inserir Aluno");
            System.out.println("2 - Buscar Aluno");
            System.out.println("3 - Listar Alunos em Ordem");
            System.out.println("4 - Exibir a Media Geral da Turma");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            try {
                opcao = scanner.nextInt();
                switch (opcao) {
                    case 1:
                        System.out.print("Digite a matricula: ");
                        int mat = scanner.nextInt();
                        scanner.nextLine(); // limpar buffer
                        System.out.print("Digite o nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Digite o curso: ");
                        String curso = scanner.nextLine();
                        System.out.print("Digite a Nota 1: ");
                        double n1 = scanner.nextDouble();
                        System.out.print("Digite a Nota 2: ");
                        double n2 = scanner.nextDouble();
 
                        if (mapaAlunos.inserir(new Aluno(mat, nome, curso, n1, n2))) {
                            System.out.println("Aluno inserido com sucesso!");
                        }
                        break;

                    case 2:
                        System.out.print("Digite a matricula para busca: ");
                        int matBusca = scanner.nextInt();
                        Aluno a = mapaAlunos.buscar(matBusca);
                        if (a != null) {
                            System.out.println("\n[Aluno Encontrado]:\n" + a);
                        } else {
                            System.out.println("Aluno nao encontrado para a matricula: " + matBusca);
                        }
                        break;

                    case 3:
                        System.out.println("\n--- Lista de Alunos Ordenados por Matricula ---");
                        mapaAlunos.listarEmOrdem();
                        break;

                    case 4:
                        System.out.printf("\nMedia Geral de todas as Medias Finais da Turma: %.2f\n", mapaAlunos.calcularMediaGeral());
                        break;

                    case 5:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opcao invalida!");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro na digitacao de dados. Certifique-se de usar numeros no formato correto.");
                scanner.nextLine(); // limpa buffer
            } catch (IllegalArgumentException e) {
                System.out.println("Erro de validacao: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
                scanner.nextLine(); // limpa buffer se necessario
            }
        } while (opcao != 5);

        scanner.close();
    }
}