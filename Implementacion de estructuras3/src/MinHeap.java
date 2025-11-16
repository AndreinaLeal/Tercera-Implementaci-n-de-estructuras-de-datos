import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Nodo> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public void insertar(int valor) {
        Nodo nuevo = new Nodo(valor);
        heap.add(nuevo);
        upHeapify(heap.size() - 1);
    }

    public Nodo eliminarMin() {
        if (heap.isEmpty()) {
            return null;
        }

        Nodo min = heap.get(0);

        Nodo ultimo = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, ultimo);
            downHeapify(0);
        }

        return min;
    }

    public Nodo peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    public void heapify(int[] arreglo) {
        heap.clear();

        for (int valor : arreglo) {
            heap.add(new Nodo(valor));
        }

        for (int i = (heap.size() - 1) / 2; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void upHeapify(int index) {
        while (index > 0) {
            int padre = (index - 1) / 2;

            if (heap.get(index).getValor() < heap.get(padre).getValor()) {
                intercambiar(index, padre);
                index = padre;
            } else {
                break;
            }
        }
    }

    private void downHeapify(int index) {
        int size = heap.size();

        while (true) {
            int izq = 2 * index + 1;
            int der = 2 * index + 2;
            int menor = index;

            if (izq < size && heap.get(izq).getValor() < heap.get(menor).getValor()) {
                menor = izq;
            }

            if (der < size && heap.get(der).getValor() < heap.get(menor).getValor()) {
                menor = der;
            }

            if (menor != index) {
                intercambiar(index, menor);
                index = menor;
            } else {
                break;
            }
        }
    }

    private void intercambiar(int a, int b) {
        Nodo temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    public void imprimirHeap() {
        if (heap.isEmpty()) {
            System.out.println("\n[ El heap está vacío ]\n");
            return;
        }

        System.out.println("\nHeap actual:");
        for (Nodo nodo : heap) {
            System.out.print(nodo.getValor() + " ");
        }
        System.out.println("\n");
    }
}
