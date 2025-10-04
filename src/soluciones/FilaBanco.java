package soluciones;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FilaBanco {

    public static void main(String[] args) {
        Queue<String> filaClientes = new LinkedList<>();
        Scanner lector = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- SIMULADOR DE FILA DE BANCO ---");
            System.out.println("1. Llega un nuevo cliente");
            System.out.println("2. Atender al siguiente cliente");
            System.out.println("3. Ver estado de la fila");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = lector.nextInt();
            lector.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    System.out.print("Introduce el nombre del cliente que llega: ");
                    String nuevoCliente = lector.nextLine();
                    filaClientes.offer(nuevoCliente);
                    System.out.println("'" + nuevoCliente + "' se ha formado en la fila.");
                    break;
                case 2:
                    // poll() es seguro: devuelve null si la cola está vacía.
                    String clienteAtendido = filaClientes.poll();
                    if (clienteAtendido != null) {
                        System.out.println("--> Se está atendiendo a: " + clienteAtendido);
                    } else {
                        System.out.println("No hay clientes en la fila para atender.");
                    }
                    break;
                case 3:
                    System.out.println("Estado actual de la fila: " + filaClientes);
                    break;
                case 0:
                    System.out.println("Cerrando el banco. ¡Hasta mañana!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}