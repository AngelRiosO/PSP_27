package com.pacazon;

import java.util.concurrent.ThreadLocalRandom;

// Segundo productor: fabrica paquetes amarillos
public class ProductorAmarillo implements Runnable {
    private final Almacen almacen;

    public ProductorAmarillo(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Tiempo de producción aleatorio entre 2 y 4 segundos
                Thread.sleep(ThreadLocalRandom.current().nextInt(2000, 4001));
                almacen.guardar(true);
            }
        } catch (InterruptedException e) {
            // El juego ha terminado: restablecemos la interrupción y salimos
            Thread.currentThread().interrupt();
        }
    }
}
