package ejerciciosClase;

import java.util.LinkedList;
import java.util.Queue;

public class DemoQueue {
    public static void main(String[] args) {
        // Usamos LinkedList como la implementación concreta de la interfaz Queue
        Queue<String> colaDeClientes = new LinkedList<>();

        System.out.println("--- Simulación de Fila de Atención ---");

        // Los clientes llegan y se añaden al final de la cola con offer()
        System.out.println("Llega Ana...");
        colaDeClientes.offer("Ana");
        System.out.println("Llega Carlos...");
        colaDeClientes.offer("Carlos");
        System.out.println("Llega Beatriz...");
        colaDeClientes.offer("Beatriz");

        System.out.println("\nCola de espera actual: " + colaDeClientes);

        // Atendemos a los clientes en el orden en que llegaron (FIFO)
        while (!colaDeClientes.isEmpty()) {
            // peek() nos deja ver quién es el siguiente sin removerlo
            String proximoEnFila = colaDeClientes.peek();
            System.out.println("\nPróximo cliente a atender: " + proximoEnFila);

            // poll() remueve y nos devuelve el elemento al frente de la cola
            String clienteAtendido = colaDeClientes.poll();
            System.out.println("--> Atendiendo y despachando a: " + clienteAtendido);

            System.out.println("Cola de espera restante: " + colaDeClientes);
        }

        System.out.println("\nNo quedan clientes en la cola.");
    }
}