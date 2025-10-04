package soluciones;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrecuenciaPalabras {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce una frase para contar la frecuencia de sus palabras:");
        // Convertimos a minúsculas y eliminamos puntuación básica para un conteo más limpio
        String frase = lector.nextLine().toLowerCase().replaceAll("[.,!?;]", "");

        // Usamos "\\s+" como separador para manejar múltiples espacios entre palabras
        String[] palabras = frase.split("\\s+");
        Map<String, Integer> frecuencias = new HashMap<>();

        for (String palabra : palabras) {
            if (frecuencias.containsKey(palabra)) {
                // Si la palabra ya está en el mapa, incrementamos su contador
                int contador = frecuencias.get(palabra);
                frecuencias.put(palabra, contador + 1);
            } else {
                // Si es la primera vez que vemos la palabra, la añadimos con contador 1
                frecuencias.put(palabra, 1);
            }
        }

        System.out.println("\n--- Frecuencia de Palabras ---");
        for (String palabra : frecuencias.keySet()) {
            System.out.println("'" + palabra + "': " + frecuencias.get(palabra) + " veces");
        }
    }
}