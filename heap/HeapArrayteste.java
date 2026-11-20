public class HeapArrayteste {
    public static void main(String[] args) {
        Heap h = new Heap(10);
        int[] entradas = {5, 3, 8, 1, 9, 2};

        for (int v : entradas) {
            h.insert(v);
        }

        System.out.println("min = " + h.min());
        System.out.println("size = " + h.size());

        while (!h.isEmpty()) {
            System.out.print(h.removeMin() + " ");   // ordenado
        }
    }
}
