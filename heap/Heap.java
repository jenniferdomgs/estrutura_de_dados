public class Heap {
    private int[] dados;
    private int tamanho;

    public Heap(int capacidade) {
        dados = new int[capacidade];
        tamanho = 0;
    }

    public int size() { return tamanho; }
    public boolean isEmpty() { return tamanho == 0; }

    public int min() {
        if (isEmpty()) {
            throw new RuntimeException("Heap vazio");
        }
        return dados[0];
    }

    public void insert(int valor) {
        if (tamanho == dados.length) {  // dobra a capacidade se encher
            dados = java.util.Arrays.copyOf(dados, dados.length * 2);
        }

        dados[tamanho] = valor;
        upHeap(tamanho);
        tamanho++;
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new RuntimeException("Heap vazio");
        }

        int min = dados[0];
        dados[0] = dados[tamanho - 1];
        tamanho--;
        downHeap(0);
        return min;
    }

    private void upHeap(int i) {
        while (i > 0) {
            int pai = (i - 1) / 2;
            if (dados[i] >= dados[pai]) {
                break;
            }

            trocarValores(i, pai);
            i = pai;
        }
    }

    private void downHeap(int i) {
        while (2 * i + 1 < tamanho) {
            int menor = 2 * i + 1;
            int dir = menor + 1;

            if (dir < tamanho && dados[dir] < dados[menor]) {
                menor = dir;
            }
            if (dados[i] <= dados[menor]) {
                break;
            }

            trocarValores(i, menor);
            i = menor;
        }
    }

    private void trocarValores(int a, int b) {
        int t = dados[a]; dados[a] = dados[b]; dados[b] = t;
    }
}