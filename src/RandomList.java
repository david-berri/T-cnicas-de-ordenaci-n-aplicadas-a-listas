import java.util.Random;

public class RandomList {
    public static DoublyLinkedList generarListaAleatoria() {
        DoublyLinkedList lista = new DoublyLinkedList();
        Random rand = new Random();
        int longitud = rand.nextInt(100) + 1; // Longitud aleatoria entre 1 y 100

        for (int i = 0; i < longitud; i++) {
            int valor = rand.nextInt(10000) + 1; // Valor aleatorio entre 1 y 10000
            lista.insertarAlFinal(valor);
        }

        return lista;
    }
}