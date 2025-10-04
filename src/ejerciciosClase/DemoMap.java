package ejerciciosClase;

import java.util.HashMap;
import java.util.Map;

public class DemoMap {
    public static void main(String[] args) {
        // Creamos un mapa donde la clave es un String (DNI) y el valor es un String (Nombre)
        Map<String, String> mapaDeNombres = new HashMap<>();

        // 1. Añadir elementos con .put(clave, valor)
        mapaDeNombres.put("12345678A", "Ana López");
        mapaDeNombres.put("87654321B", "Carlos Mora");
        mapaDeNombres.put("11223344C", "Beatriz Solano");

        // Si la clave ya existe, .put() actualiza el valor
        mapaDeNombres.put("12345678A", "Ana López de Pérez");

        System.out.println("Mapa completo: " + mapaDeNombres);

        // 2. Obtener un valor con .get(clave)
        String nombre = mapaDeNombres.get("87654321B");
        System.out.println("\nEl nombre para el DNI 87654321B es: " + nombre);

        // 3. Comprobar si una clave existe con .containsKey()
        boolean existe = mapaDeNombres.containsKey("99999999Z");
        System.out.println("¿Existe la clave 99999999Z? " + existe);

        // 4. Recorrer el mapa usando el conjunto de claves (keySet)
        System.out.println("\n--- Recorriendo el mapa ---");
        for (String dni : mapaDeNombres.keySet()) {
            String valorNombre = mapaDeNombres.get(dni);
            System.out.println("Clave: " + dni + " -> Valor: " + valorNombre);
        }
    }
}