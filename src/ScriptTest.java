// Script para guardar el tiempo de ejecución en un archivo .csv
import java.io.FileWriter;
import java.io.IOException;

public class ScriptTest {
    public static void main(String[] args) {
        
        String resultsFile = "benchmark_results.csv";

        // Abrir FileWriter para escribir en el CSV
        try (FileWriter writer = new FileWriter(resultsFile)) {
            // Escribir encabezado del CSV
            writer.write("Length,Time(ms)\n");

            // Realizar 1000 iteraciones
            for (int i = 0; i < 1000; i++) {
                // Generar lista con longitud aleatoria
                DoublyLinkedList lista = RandomList.generarListaAleatoria();
                int length = Algoritmo.getSize(lista); // Usar getSize de DoublyLinkedList

                // Medir tiempo de ejecución
                long start = System.nanoTime();
                Algoritmo.quicksort(lista);
                long end = System.nanoTime();

                // Calcular duración en milisegundos
                long duration = (end - start)/ 1000000; // Convertir de nanosegundos a milisegundos

                // Escribir fila en el CSV
                writer.write(length + "," + duration + "\n");

                // Imprimir en consola para monitoreo
                System.out.println(length + "," + duration);
            }
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo CSV: " + e.getMessage());
        }
    }
}