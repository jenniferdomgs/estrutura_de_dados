public class TesteHash {
    public static void main(String[] args) {
        testar("HashLinearProbing", new HashLinearProbing(5));
        testar("HashDuplo", new HashDuplo(5));
    }

    private static void testar(String nome, Hash h) {
        System.out.println("Método de tratamento: " + nome);

        // ehVazia e tamanho
        System.out.println("ehVazia: " + h.ehVazia());
        System.out.println("tamanho: " + h.tamanho());

        // inserirValor
        h.inserirValor("a", 1);
        h.inserirValor("b", 2);
        h.inserirValor("c", 3);
        System.out.println("tamanho após 3 inserções: " + h.tamanho());
        System.out.println("ehVazia: " + h.ehVazia());

        // buscarValor
        System.out.println("buscarValor('a'): " + h.buscarValor("a"));
        System.out.println("buscarValor('x'): " + h.buscarValor("x"));

        // contemChave
        System.out.println("contemChave('b'): " + h.contemChave("b"));
        System.out.println("contemChave('x'): " + h.contemChave("x"));

        // atualização
        h.inserirValor("a", 99);
        System.out.println("buscarValor('a') após atualizar: " + h.buscarValor("a"));
        System.out.println("tamanho após atualizar: " + h.tamanho());

        // removerValor
        System.out.println("removerValor('b'): " + h.removerValor("b"));
        System.out.println("removerValor('b') de novo: " + h.removerValor("b"));
        System.out.println("contemChave('b'): " + h.contemChave("b"));
        System.out.println("tamanho após remoção: " + h.tamanho());

        // fatorCarga
        System.out.println("fatorCarga: " + h.fatorCarga());

        // imprimirTabela
        h.imprimirTabela();

        // limpar
        h.limpar();
        System.out.println("ehVazia após limpar: " + h.ehVazia());
        System.out.println("tamanho após limpar: " + h.tamanho());
        System.out.println();
    }
}