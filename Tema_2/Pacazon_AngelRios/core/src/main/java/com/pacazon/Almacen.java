package com.pacazon;

// Almacén compartido entre los productores y el consumidor (máximo 5 paquetes)
public class Almacen {
    public static final int CAPACIDAD = 5;

    // true = paquete amarillo, false = paquete normal
    private final boolean[] paquetes = new boolean[CAPACIDAD];
    private int cantidad = 0;

    // Guarda un paquete. Si el almacén está lleno, el productor espera
    public synchronized void guardar(boolean amarillo) throws InterruptedException {
        while (cantidad == CAPACIDAD) {
            wait();
        }
        paquetes[cantidad] = amarillo;
        cantidad++;
        notifyAll();
    }

    // Saca un paquete. Si el almacén está vacío, el consumidor espera
    public synchronized boolean sacar() throws InterruptedException {
        while (cantidad == 0) {
            wait();
        }
        cantidad--;
        notifyAll();
        return paquetes[cantidad];
    }

    // Número de paquetes guardados (para dibujar la barra del almacén)
    public synchronized int getCantidad() {
        return cantidad;
    }
}
