public class App {
    public static void main(String[] args) throws Exception {
        
        DoublyLinkedList lista = RandomList.generarListaAleatoria();

        System.out.println(lista);

        Algoritmo.quicksort(lista);

        System.out.println(lista);

    }
}
