import java.util.Random;

class Algoritmo {
    public static DoublyLinkedList[] partition(DoublyLinkedList lista) {
        if (lista.head == null) return new DoublyLinkedList[]{new DoublyLinkedList(), new DoublyLinkedList()};

        // Crear dos nuevas listas
        DoublyLinkedList menoresQuePivote = new DoublyLinkedList();
        DoublyLinkedList pivoteMayores = new DoublyLinkedList();

        // Usar el dato del head como pivote
        int pivote = lista.head.data;
        NodoDoble actual = lista.head;
        NodoDoble siguienteNodo = null;
        // Recorrer y particionar
        while (actual != null) {
            siguienteNodo = actual.next;
            if (actual.data < pivote) {
                actual.next = null;
                actual.prev = null;
                menoresQuePivote.insertarAlFinal(actual.data);
            } else {
                actual.next = null;
                actual.prev = null;
                pivoteMayores.insertarAlFinal(actual.data);
            }
            actual = siguienteNodo;
        }

        // Asegurar que el pivote esté en la segunda lista
        if (pivoteMayores.head == null) {
            pivoteMayores.insertarAlFinal(pivote);
        }

        return new DoublyLinkedList[]{menoresQuePivote, pivoteMayores};
    }

    public static void quicksort(DoublyLinkedList lista) {

        if (lista.head == null || lista.head.next == null) return;

        // Particionar la lista
        DoublyLinkedList[] particiones = partition(lista);
        DoublyLinkedList izquierda = particiones[0];
        DoublyLinkedList pivoteYMayores = particiones[1];

        // Ordenar recursivamente las sublistas
        quicksort(izquierda);
        quicksort(pivoteYMayores);

        // Concatenar las listas ordenadas
        lista.head = null;
        lista.tail = null;
        NodoDoble actual = izquierda.head;
        while (actual != null) {
            lista.insertarAlFinal(actual.data);
            actual = actual.next;
        }
        actual = pivoteYMayores.head;
        while (actual != null) {
            lista.insertarAlFinal(actual.data);
            actual = actual.next;
        }
    }

    public static void shuffle(DoublyLinkedList lista) {
        if (lista.head == null || lista.head.next == null) return;

        Random rand = new Random();
        NodoDoble actual = lista.head;
        while (actual != null) {
            // Seleccionar un índice aleatorio desde el inicio hasta el nodo actual
            int indiceAleatorio = rand.nextInt(getSize(lista));
            NodoDoble nodoAleatorio = getNodeAtIndex(lista, indiceAleatorio);

            // Intercambiar datos
            int temp = actual.data;
            actual.data = nodoAleatorio.data;
            nodoAleatorio.data = temp;

            actual = actual.next;
        }
    }

    // Método auxiliar para obtener el tamaño de la lista
    private static int getSize(DoublyLinkedList lista) {
        int size = 0;
        NodoDoble actual = lista.head;
        while (actual != null) {
            size++;
            actual = actual.next;
        }
        return size;
    }

    // Método auxiliar para obtener el nodo en un índice dado
    private static NodoDoble getNodeAtIndex(DoublyLinkedList lista, int index) {
        NodoDoble actual = lista.head;
        for (int i = 0; i < index && actual != null; i++) {
            actual = actual.next;
        }
        return actual;
    }
}