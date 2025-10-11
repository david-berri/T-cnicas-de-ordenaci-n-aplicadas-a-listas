import java.util.Random;

public class RandomList {
    public static DoublyLinkedList generarListaAleatoria() {
        DoublyLinkedList lista = new DoublyLinkedList();
        Random rand = new Random();
        int longitud = rand.nextInt(5000) + 1; // Longitud aleatoria entre 1 y 5000

        lista = GeneradorADTs.generar(longitud);

        return lista;
    }
}