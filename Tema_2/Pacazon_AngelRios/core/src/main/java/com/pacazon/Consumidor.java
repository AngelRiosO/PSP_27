package com.pacazon;

import com.badlogic.gdx.Gdx;
import java.util.concurrent.ThreadLocalRandom;

// Consumidor: saca paquetes del almacén y los lanza al juego
public class Consumidor implements Runnable {
    private final Almacen almacen;
    private final Main juego;

    public Consumidor(Almacen almacen, Main juego) {
        this.almacen = almacen;
        this.juego = juego;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Tiempo de servicio aleatorio entre 1 y 2,5 segundos
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 2501));
                boolean amarillo = almacen.sacar();
                // El paquete se añade desde el hilo de libGDX para no romper la lista
                Gdx.app.postRunnable(() -> juego.lanzarPaquete(amarillo));
            }
        } catch (InterruptedException e) {
            // El juego ha terminado: restablecemos la interrupción y salimos
            Thread.currentThread().interrupt();
        }
    }
}
