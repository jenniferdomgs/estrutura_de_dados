public interface Hash {
    void inserirValor(Object chave, Object valor);

    Object buscarValor(Object chave);

    boolean contemChave(Object chave);

    Object removerValor(Object chave);

    int tamanho();

    double fatorCarga();

    void limpar();

    void imprimirTabela();

    default boolean ehVazia() {
        return tamanho() == 0;
    }
}