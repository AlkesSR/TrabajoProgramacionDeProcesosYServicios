package trabajo_de_enfoque;

import java.util.concurrent.Semaphore;

public class Cliente extends Thread {
    private String nombre;
    private Semaphore controlAcceso;

    public Cliente(String nombre, Semaphore semaforo) {
        this.nombre = nombre;
        this.controlAcceso = semaforo;
    }

    @Override
    public void run() {
        try {
            controlAcceso.acquire(); 

            int numeroCoche = Concesionario.cochesDisponibles.take();

            synchronized (System.out) {
                System.out.println(nombre + "... probando vehículo... " + numeroCoche);
            }

            // HACEMOS QUE EL TIEMPO SEA ALEATORIO (entre 1 y 3 segundos) para darle mas realismo y
            //  no de los resultados al instante, tambien evita que colapsen la consola
            int tiempoPrueba = (int) (Math.random() * 2000) + 1000;
            Thread.sleep(tiempoPrueba); 

            synchronized (System.out) {
                System.out.println(nombre + "... terminó de probar el vehículo... " + numeroCoche);
                
                // añado este comentario para ver como utilizan el coche nada mas lo deja el cliente anterior
                System.out.println("\n///////  Está libre el coche " + numeroCoche);
            }

            // Devolvemos coche y soltamos semáforo
            Concesionario.cochesDisponibles.put(numeroCoche);
            controlAcceso.release(); 

        } catch (InterruptedException e) {
            System.out.println("Error en un hilo.");
        }
    }
}


