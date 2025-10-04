package ejerciciosClase;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Inventario {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("A101", 50); // Producto A101 tiene 50 unidades
        stock.put("B205", 25);
        stock.put("C300", 100);

        Scanner lector = new Scanner(System.in);

        System.out.println("--- Sistema de Inventario ---");
        System.out.println("Inventario actual:");

        // Imprimir el inventario de forma ordenada
        for (String codigo : stock.keySet()) {
            System.out.println("- Producto: " + codigo + ", Stock: " + stock.get(codigo));
        }

        System.out.print("\n¿Qué producto se vendió? (ej. A101): ");
        String productoVendido = lector.nextLine().toUpperCase(); // Convertimos a mayúsculas

        System.out.print("¿Cuántas unidades se vendieron?: ");
        int cantidadVendida = lector.nextInt();

        // Verificamos si el producto existe en nuestro inventario
        if (stock.containsKey(productoVendido)) {
            int stockActual = stock.get(productoVendido);

            // Actualizamos el stock
            int nuevoStock = stockActual - cantidadVendida;
            stock.put(productoVendido, nuevoStock);

            System.out.println("Venta registrada. El nuevo stock de " + productoVendido + " es: " + nuevoStock);
        } else {
            System.out.println("Error: El producto no existe en el inventario.");
        }

        System.out.println("\nInventario final: " + stock);
    }
}