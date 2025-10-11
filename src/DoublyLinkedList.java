// Implementación generada por IA para una lista doblemente enlazada
public class DoublyLinkedList {
    
    public NodoDoble head;
    public NodoDoble tail;

    // Constructor
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    // Insertar al final
    public void insertarAlFinal(Person data) {
        NodoDoble nuevoNodo = new NodoDoble(data);
        if (head == null) { // lista vacía
            head = tail = nuevoNodo;
        } else {
            tail.next = nuevoNodo;
            nuevoNodo.prev = tail;
            tail = nuevoNodo;
        }
    }

    // Insertar al inicio
    public void insertarAlInicio(Person data) {
        NodoDoble nuevoNodo = new NodoDoble(data);
        if (head == null) { // lista vacía
            head = tail = nuevoNodo;
        } else {
            nuevoNodo.next = head;
            head.prev = nuevoNodo;
            head = nuevoNodo;
        }
    }

    // Eliminar un nodo por valor
    public void eliminar(int data) {
        NodoDoble actual = head;

        while (actual != null) {
            if (actual.data.equals(data)) {
                if (actual == head) {
                    head = actual.next;
                    if (head != null) head.prev = null;
                } else if (actual == tail) {
                    tail = actual.prev;
                    if (tail != null) tail.next = null;
                } else {
                    actual.prev.next = actual.next;
                    actual.next.prev = actual.prev;
                }
                return;
            }
            actual = actual.next;
        }
        System.out.println("Elemento no encontrado: " + data);
    }

    // Buscar un valor
    public boolean buscar(Person data) {
        NodoDoble actual = head;
        while (actual != null) {
            if (actual.data.equals(data)) {
                return true;
            }
            actual = actual.next;
        }
        return false;
    }

    // Imprimir lista hacia adelante
    public void imprimirHaciaAdelante() {
        NodoDoble actual = head;
        System.out.print("Lista (inicio → fin): ");
        while (actual != null) {
            System.out.print(actual.data + " ");
            actual = actual.next;
        }
        System.out.println();
    }

    // Imprimir lista hacia atrás
    public void imprimirHaciaAtras() {
        NodoDoble actual = tail;
        System.out.print("Lista (fin → inicio): ");
        while (actual != null) {
            System.out.print(actual.data + " ");
            actual = actual.prev;
        }
        System.out.println();
    }

}