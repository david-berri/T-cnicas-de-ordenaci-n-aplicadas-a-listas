import java.util.Random;

public class Algoritmo {
    public static DoublyLinkedList[] partition(DoublyLinkedList lista) {
        if (lista == null || lista.head == null) {
            return new DoublyLinkedList[]{new DoublyLinkedList(), new DoublyLinkedList(), new DoublyLinkedList()};
        }

        // Crear tres listas: menores, iguales (para el pivote y duplicados), mayores
        DoublyLinkedList menores = new DoublyLinkedList();
        DoublyLinkedList iguales = new DoublyLinkedList();
        DoublyLinkedList mayores = new DoublyLinkedList();

        // Usar el dato del head como pivote
        Person pivote = lista.head.data;
        NodoDoble actual = lista.head;

        // Particionar todos los nodos, incluyendo el pivote
        while (actual != null) {
            NodoDoble siguiente = actual.next;
            actual.next = null;
            actual.prev = null;
            int comparison = actual.data.compareTo(pivote); /// Implementación de la interfaz comparable
            if (comparison < 0) {
                menores.insertarAlFinal(actual.data);
            } else if (actual.data.equals(pivote)) {
                iguales.insertarAlFinal(actual.data);
            } else {
                mayores.insertarAlFinal(actual.data);
            }
            actual = siguiente;
        }

        return new DoublyLinkedList[]{menores, iguales, mayores};
    }

    public static void quicksort(DoublyLinkedList lista) {
        if (lista == null || lista.head == null || lista.head.next == null) {
            return;
        }

        // Particionar la lista
        DoublyLinkedList[] particiones = partition(lista);
        DoublyLinkedList menores = particiones[0];
        DoublyLinkedList iguales = particiones[1];
        DoublyLinkedList mayores = particiones[2];

        // Ordenar recursivamente solo menores y mayores
        quicksort(menores);
        quicksort(mayores);

        // Limpiar la lista original
        lista.head = null;
        lista.tail = null;

        // Concatenar: menores + iguales + mayores
        NodoDoble actual = menores.head;
        while (actual != null) {
            lista.insertarAlFinal(actual.data);
            actual = actual.next;
        }

        actual = iguales.head;
        while (actual != null) {
            lista.insertarAlFinal(actual.data);
            actual = actual.next;
        }

        actual = mayores.head;
        while (actual != null) {
            lista.insertarAlFinal(actual.data);
            actual = actual.next;
        }
    }

    public static void shuffle(DoublyLinkedList lista) {
        if (lista == null || lista.head == null || lista.head.next == null) return;

        Random rand = new Random();
        NodoDoble actual = lista.head;
        while (actual != null) {
            int indiceAleatorio = rand.nextInt(getSize(lista));
            NodoDoble nodoAleatorio = getNodeAtIndex(lista, indiceAleatorio);
            Person temp = actual.data;
            actual.data = nodoAleatorio.data;
            nodoAleatorio.data = temp;
            actual = actual.next;
        }
    }

    public static int getSize(DoublyLinkedList lista) {
        if (lista == null || lista.head == null) return 0;
        int size = 0;
        NodoDoble actual = lista.head;
        while (actual != null) {
            size++;
            actual = actual.next;
        }
        return size;
    }

    private static NodoDoble getNodeAtIndex(DoublyLinkedList lista, int index) {
        if (lista == null || lista.head == null) return null;
        NodoDoble actual = lista.head;
        for (int i = 0; i < index && actual != null; i++) {
            actual = actual.next;
        }
        return actual;
    }
}