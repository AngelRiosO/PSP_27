# 09_Pacazon

Juego libGDX con hilos: dos productores (paquetes marrones y amarillos) llenan un almacén
y un consumidor lanza los paquetes. La camioneta (flechas ← →) debe recogerlos.
Cada paquete que toca el suelo quita una vida. Sin vidas, el juego interrumpe los hilos,
hace dispose y se cierra.

## Ejecutar

```
./gradlew lwjgl3:run
```
