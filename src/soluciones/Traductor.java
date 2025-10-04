package soluciones;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Traductor {
    public static void main(String[] args) {
        Map<String, String> diccionario = new HashMap<>();
        diccionario.put("house", "casa");
        diccionario.put("car", "coche");
        diccionario.put("dog", "perro");
        diccionario.put("cat", "gato");
        diccionario.put("world", "mundo");

        Scanner lector = new Scanner(System.in);
        System.out.print("Introduce una palabra en inglés para traducir: ");
        String palabra = lector.nextLine().toLowerCase();

        String traduccion = diccionario.get(palabra);

        if (traduccion != null) {
            System.out.println("La traducción de '" + palabra + "' es: '" + traduccion + "'");
        } else {
            System.out.println("La palabra '" + palabra + "' no se encontró en el diccionario.");
        }
    }
}