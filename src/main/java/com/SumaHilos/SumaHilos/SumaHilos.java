package com.mycompany.sumahilos;
import java.util.Random;

/**
 * Clase que representa un hilo que genera un número aleatorio
 * dentro de un rango específico.
 */
class HiloAleatorio extends Thread {
    public int min;
    public int max;
    public int numeroGenerado;

    // Constructor del hilo
    public HiloAleatorio(int min, int max) {
        this.min = min;
        this.max = max;
    }

    // El método run() se ejecuta cuando el hilo es iniciado.
    @Override
    public void run () {
        Random rand = new Random();
        // Genera un número aleatorio entre min y max (inclusive)
        this.numeroGenerado = rand.nextInt(max - min + 1) + min;
        System.out.println(Thread.currentThread().getName() + " ha generado el número: " + this.numeroGenerado);
    }

    // Método para obtener el número generado por el hilo
    public int getNumero() {
        return numeroGenerado;
    }
}

/**
 * Clase principal que crea y gestiona los hilos para generar y sumar los números.
 */
public class SumaHilos {
    public static void main(String[] args) {
        System.out.println("Iniciando los hilos...");

        // Creamos el primer hilo para el rango del 1 al 100
        HiloAleatorio hilo1 = new HiloAleatorio(1, 100);

        // Creamos el segundo hilo para el rango del 100 al 150
        HiloAleatorio hilo2 = new HiloAleatorio(100, 150);

        // Iniciamos la ejecución de ambos hilos
        hilo1.start();
        hilo2.start();

        try {
            // Esperamos a que el primer hilo termine su ejecución
            hilo1.join();

            // Esperamos a que el segundo hilo termine su ejecución
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Una vez que ambos hilos han terminado, obtenemos los resultados
        int num1 = hilo1.getNumero();
        int num2 = hilo2.getNumero();

        // Realizamos la suma de los números generados
        int sumaTotal = num1 + num2;

        System.out.println ("\n--- Resultados ---");
        System.out.println ("Número del primer hilo: " + num1);
        System.out.println ("Número del segundo hilo: " + num2);
        System.out.println ("La suma de los números es: " + sumaTotal);
    }
}