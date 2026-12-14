package com.pacazon;

import java.util.concurrent.ThreadLocalRandom;

// Productor que fabrica paquetes normales (marrones)
public class Productor implements Runnable {
    private final Almacen almacen;

    public Productor(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Tiempo de producción aleatorio entre 1 y 3 segundos
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3001));
                almacen.guardar(false);
            }
        } catch (InterruptedException e) {
            // El juego ha terminado: restablecemos la interrupción y salimos
            Thread.currentThread().interrupt();
        }
    }
}
