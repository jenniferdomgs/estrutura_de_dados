public class HashLinearProbing implements Hash {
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

    public HashLinearProbing(int tamanho) {
        this.tabelaHash = new Par[Math.max(tamanho, 2)];
        this.qtddChaves = 0;
    }

    @Override
    public int tamanho() {
        return qtddChaves;
    }

    // calcula o fator de carga p/ verificar se precisa duplicar
    @Override
    public double fatorCarga() {
        return (double) qtddChaves / tabelaHash.length;
    }

    private int hash(Object chave) {
        return Math.floorMod(chave.hashCode(), tabelaHash.length);
    }

    private int buscarIndice(Object chave) {
        if (chave == null) {
            return -1;
        }

        int indice = hash(chave);

        for (int i = 0; i < tabelaHash.length; i++) {
            Par atual = tabelaHash[indice];

            if (atual == null) {
                return -1;
            }

            if (atual != removido && atual.chave.equals(chave)) {
                return indice;
            }

            indice = (indice + 1) % tabelaHash.length;
        }

        return -1;
    }

    private void inserirInterno(Object chave, Object valor) {
        int indice = hash(chave);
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

            indice = (indice + 1) % tabelaHash.length;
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

    // duplica a capacidade
    private void rehash() {
        Par[] tabelaAntiga = tabelaHash;

        tabelaHash = new Par[tabelaHash.length * 2];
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