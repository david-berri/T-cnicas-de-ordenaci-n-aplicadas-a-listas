public class App {
    public static void main(String[] args) throws Exception {
    
        DoublyLinkedList lista = RandomList.generarListaAleatoria();

        lista.imprimirHaciaAdelante();

        Algoritmo.shuffle(lista);

        lista.imprimirHaciaAdelante();

        Algoritmo.quicksort(lista);
            
        lista.imprimirHaciaAdelante();

    }
}