package trabajo_de_enfoque;

import java.util.concurrent.Semaphore;
import java.util.concurrent.LinkedBlockingQueue;

public class Concesionario {
    // Usamos una cola para que los números de coche no se repitan y se den en orden
    public static LinkedBlockingQueue<Integer> cochesDisponibles = new LinkedBlockingQueue<>();

    public static void main(String[] args) {
        // Metemos los 4 coches iniciales
        cochesDisponibles.add(1);
        cochesDisponibles.add(2);
        cochesDisponibles.add(3);
        cochesDisponibles.add(4);
    	
        // Se crea un semáforo con 4 permisos (los 4 coches disponibles)
        // Cuando es 'true' activa la equidad para evitar inanición y que ninguno se quede ultimo
        Semaphore coches = new Semaphore(4, true); 

        System.out.println("-----Concesionario: 4 coches para 9 clientes -----");

        // se crea y se lanza 
        for (int i = 1; i <= 9; i++) {
            Cliente c = new Cliente("Cliente_" + i, coches);
            c.start(); // Se inicia el hilo
        }
    }
}

