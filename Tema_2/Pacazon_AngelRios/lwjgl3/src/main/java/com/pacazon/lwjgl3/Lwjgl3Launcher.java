package com.pacazon.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.pacazon.Main;

// Lanzador de escritorio: abre la ventana y arranca el juego
public class Lwjgl3Launcher {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration configuracion = new Lwjgl3ApplicationConfiguration();
        configuracion.setTitle("Pacazon");
        configuracion.setWindowedMode(800, 600);
        configuracion.useVsync(true);
        configuracion.setForegroundFPS(60);
        new Lwjgl3Application(new Main(), configuracion);
    }
}
