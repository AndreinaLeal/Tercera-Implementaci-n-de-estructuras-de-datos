import java.util.Scanner;

public class Menu {

    private MinHeap heap;
    private Scanner sc;

    public Menu() {
        heap = new MinHeap();
        sc = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("=========================================");
            System.out.println("      MENÚ - MIN HEAP (Montículo)");
            System.out.println("=========================================");
            System.out.println("1. Insertar un valor");
            System.out.println("2. Eliminar el mínimo");
            System.out.println("3. Ver el mínimo (peek)");
            System.out.println("4. Heapify desde un arreglo");
            System.out.println("5. Mostrar heap");
            System.out.println("6. Salir");
            System.out.println("=========================================");
            System.out.print("Seleccione una opción: ");

            opcion = validarEntero();

            switch (opcion) {
                case 1:
                    System.out.print("Digite el valor a insertar: ");
                    int v = validarEntero();
                    heap.insertar(v);
                    System.out.println("Valor insertado correctamente.\n");
                    break;

                case 2:
                    Nodo eliminado = heap.eliminarMin();
                    if (eliminado == null) {
                        System.out.println("El heap está vacío.\n");
                    } else {
                        System.out.println("Se eliminó el valor mínimo: " + eliminado.getValor() + "\n");
                    }
                    break;

                case 3:
                    Nodo min = heap.peek();
                    if (min == null) {
                        System.out.println("El heap está vacío.\n");
                    } else {
                        System.out.println("El valor mínimo es: " + min.getValor() + "\n");
                    }
                    break;

                case 4:
                    System.out.print("Digite cuántos valores tendrá el arreglo: ");
                    int n = validarEntero();
                    int[] arreglo = new int[n];

                    for (int i = 0; i < n; i++) {
                        System.out.print("Valor " + (i + 1) + ": ");
                        arreglo[i] = validarEntero();
                    }

                    heap.heapify(arreglo);
                    System.out.println("\nHeap creado correctamente desde el arreglo.\n");
                    break;

                case 5:
                    heap.imprimirHeap();
                    break;

                case 6:
                    System.out.println("\n¡Gracias por usar el programa!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.\n");
            }

        } while (opcion != 6);
    }

    private int validarEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida. Intente de nuevo: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
