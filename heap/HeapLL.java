import javax.naming.InvalidNameException;

public class HeapLL {
    private NoHeap raiz;
    private int tamanho;

    public HeapLL() {
        this.raiz = null;
        this.tamanho = 0;
    }

    public int size() { return tamanho; }
    public boolean isEmpty() { return tamanho == 0; }

    public int min() {
        if (isEmpty()) {
            throw new RuntimeException("Heap vazio");
        }
        return raiz.valor;
    }

    // todos os nós da raiz até a posição pos (posições numeradas a partir de 1)
    private NoHeap[] caminho(int pos) {
        int passos = 31 - Integer.numberOfLeadingZeros(pos); // numero de bits - 1
        NoHeap[] path = new NoHeap[passos + 1];
        path[0] = raiz;
        for (int i = 1; i <= passos; i++) {
            int bit = (pos >> (passos - i)) & 1;
            path[i] = (bit == 0) ? path[i - 1].esquerdo : path[i - 1].direito;
        }
        return path;
    }

    public void insert(int valor) {
        NoHeap novo = new NoHeap(valor);
        int pos = tamanho + 1;

        if (raiz == null) {
            raiz = novo;
        } else {
            NoHeap[] pathPai = caminho(pos / 2);
            NoHeap pai = pathPai[pathPai.length - 1];
            if (pos % 2 == 0) {
                pai.esquerdo = novo;
            }
            else {
                pai.direito = novo;
            }
        }
        tamanho++;

        // up-heap: sobe trocando valores
        NoHeap[] path = caminho(pos);
        for (int i = path.length - 1; i > 0; i--) {
            if (path[i].valor >= path[i - 1].valor) {
                break;
            }
            trocarValores(path[i], path[i - 1]);
        }
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new HeapVaziaException("Heap vazia!");
        }
        int min = raiz.valor;

        if (tamanho == 1) {
            raiz = null;
        } else {
            NoHeap[] path = caminho(tamanho);
            NoHeap ultimo = path[path.length - 1];
            NoHeap pai = path[path.length - 2];

            raiz.valor = ultimo.valor;
            if (tamanho % 2 == 0) {
                pai.esquerdo = null;
            }
            else {
                pai.direito = null;
            }

            downHeap(raiz);
        }
        tamanho--;
        return min;
    }

    private void downHeap(NoHeap atual) {
        while (true) {
            NoHeap menor = atual;
            if (atual.esquerdo != null && atual.esquerdo.valor < menor.valor) {
                menor = atual.esquerdo;
            }
            if (atual.direito != null && atual.direito.valor < menor.valor) {
                menor = atual.direito;
            }
            if (menor == atual) {
                break;
            }

            trocarValores(atual, menor);
            atual = menor;
        }
    }

    private void trocarValores(NoHeap a, NoHeap b) {
        int t = a.valor;
        a.valor = b.valor;
        b.valor = t;
    }
}