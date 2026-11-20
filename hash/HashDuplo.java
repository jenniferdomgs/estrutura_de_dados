public class HashDuplo implements Hash {
    private static class Par {
        Object chave;
        Object valor;

        Par(Object chave, Object valor) {
            this.chave = chave;
            this.valor = valor;
        }
    }

    private static final Par removido = new Par(null, null);
    private Par[] tabelaHash;
    private int qtddChaves;

    // o tamanho da tabela é sempre primo, assim qualquer passo = (1...tamanho-1)
    public HashDuplo(int tamanho) {
        this.tabelaHash = new Par[proximoPrimo(Math.max(tamanho, 2))];
        this.qtddChaves = 0;
    }

    @Override
    public int tamanho() {
        return qtddChaves;
    }

    @Override
    public double fatorCarga() {
        return (double) qtddChaves / tabelaHash.length;
    }

    // primeira função: posição inicial
    private int hash1(Object chave) {
        return Math.floorMod(chave.hashCode(), tabelaHash.length);
    }

    // segunda função: passo entre 1 e tamanho-1 (nunca é 0)
    private int hash2(Object chave) {
        return 1 + Math.floorMod(chave.hashCode(), tabelaHash.length - 1);
    }

    private static boolean ehPrimo(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    private static int proximoPrimo(int n) {
        while (!ehPrimo(n)) {
            n++;
        }

        return n;
    }

    private int buscarIndice(Object chave) {
        if (chave == null) {
            return -1;
        }

        int indice = hash1(chave);
        int passo = hash2(chave);

        for (int i = 0; i < tabelaHash.length; i++) {
            Par atual = tabelaHash[indice];

            if (atual == null) {
                return -1;
            }

            if (atual != removido && atual.chave.equals(chave)) {
                return indice;
            }

            indice = (indice + passo) % tabelaHash.length;
        }

        return -1;
    }

    private void inserirInterno(Object chave, Object valor) {
        int indice = hash1(chave);
        int passo = hash2(chave);
        int primeiraRemovida = -1;

        for (int i = 0; i < tabelaHash.length; i++) {
            Par atual = tabelaHash[indice];

            if (atual == null) {
                if (primeiraRemovida != -1) {
                    indice = primeiraRemovida;
                }

                tabelaHash[indice] = new Par(chave, valor);
                qtddChaves++;
                return;
            }

            if (atual == removido && primeiraRemovida == -1) {
                primeiraRemovida = indice;
            }

            indice = (indice + passo) % tabelaHash.length;
        }

        if (primeiraRemovida != -1) {
            tabelaHash[primeiraRemovida] = new Par(chave, valor);
            qtddChaves++;
        }
    }

    @Override
    public void inserirValor(Object chave, Object valor) {
        if (chave == null) {
            throw new IllegalArgumentException("A chave não pode ser nula.");
        }

        int existente = buscarIndice(chave);

        if (existente != -1) {
            tabelaHash[existente].valor = valor;
            return;
        }

        if ((double) (qtddChaves + 1) / tabelaHash.length > 0.7) {
            rehash();
        }

        inserirInterno(chave, valor);
    }

    @Override
    public Object buscarValor(Object chave) {
        int indice = buscarIndice(chave);
        return indice == -1 ? null : tabelaHash[indice].valor;
    }

    @Override
    public boolean contemChave(Object chave) {
        return buscarIndice(chave) != -1;
    }

    @Override
    public Object removerValor(Object chave) {
        int indice = buscarIndice(chave);

        if (indice == -1) {
            return null;
        }

        Object valorRemovido = tabelaHash[indice].valor;
        tabelaHash[indice] = removido;
        qtddChaves--;

        return valorRemovido;
    }

    // aumenta a capacidade para o primeiro primo >= dobro do tamanho atual
    private void rehash() {
        Par[] tabelaAntiga = tabelaHash;

        tabelaHash = new Par[proximoPrimo(tabelaHash.length * 2)];
        qtddChaves = 0;

        for (Par e : tabelaAntiga) {
            if (e != null && e != removido) {
                inserirInterno(e.chave, e.valor);
            }
        }
    }

    @Override
    public void limpar() {
        tabelaHash = new Par[tabelaHash.length];
        qtddChaves = 0;
    }

    @Override
    public void imprimirTabela() {
        for (int i = 0; i < tabelaHash.length; i++) {
            System.out.print("Indice " + i + ": ");

            if (tabelaHash[i] == null) {
                System.out.println("Vazio");
            } else if (tabelaHash[i] == removido) {
                System.out.println("Removido");
            } else {
                System.out.println("Chave: " + tabelaHash[i].chave + " | Valor: " + tabelaHash[i].valor);
            }
        }

        System.out.println("Quantidade de chaves: " + qtddChaves);
        System.out.println("Capacidade: " + tabelaHash.length);
    }
}