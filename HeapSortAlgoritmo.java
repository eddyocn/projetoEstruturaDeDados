import java.util.Arrays;

public class HeapSortAlgoritmo {

    public void ordenar(int vetor[]) {
        int n = vetor.length;

        // 1. Constroi o Max-Heap (rearranja o vetor)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(vetor, n, i);
        }

        // 2. Extrai um por um os elementos do heap
        for (int i = n - 1; i > 0; i--) {
            // Move a raiz atual (maior) para o final do vetor
            int temp = vetor[0];
            vetor[0] = vetor[i];
            vetor[i] = temp;

            // Chama o heapify na raiz reduzida do heap
            heapify(vetor, i, 0);
        }
    }

    // Funcao auxiliar para reorganizar uma subarvore com raiz no indice i
    private void heapify(int vetor[], int tamanhoHeap, int raizIndice) {
        int maior = raizIndice; // Inicializa o maior como a raiz
        int esquerdo = 2 * raizIndice + 1; // filho esquerdo
        int direito = 2 * raizIndice + 2; // filho direito

        // Se o filho esquerdo for maior que a raiz
        if (esquerdo < tamanhoHeap && vetor[esquerdo] > vetor[maior]) {
            maior = esquerdo;
        }

        // Se o filho direito for maior que o maior elemento ate aqui
        if (direito < tamanhoHeap && vetor[direito] > vetor[maior]) {
            maior = direito;
        }

        // Se o maior nao for a propria raiz
        if (maior != raizIndice) {
            int troca = vetor[raizIndice];
            vetor[raizIndice] = vetor[maior];
            vetor[maior] = troca;

            // Recursivamente aplica o heapify na subarvore afetada
            heapify(vetor, tamanhoHeap, maior);
        }
    }

    public static void main(String[] args) {
        int[] vetorOriginal = {12, 5, 20, 3, 18, 7, 10};
        
        System.out.println("Vetor antes da ordenacao: " + Arrays.toString(vetorOriginal));

        HeapSortAlgoritmo hs = new HeapSortAlgoritmo();
        hs.ordenar(vetorOriginal);

        System.out.println("Vetor depois do HeapSort: " + Arrays.toString(vetorOriginal));
    }
}