package com.pacazon;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.concurrent.ThreadLocalRandom;

// Juego Pacazon: la camioneta recoge los paquetes que salen del almacén
public class Main extends ApplicationAdapter {
    private static final int VIDAS_INICIALES = 3;
    private static final float VELOCIDAD_CAMIONETA = 300;

    private SpriteBatch batch;
    private Texture texturaPaquete;
    private Texture texturaPaqueteAmarillo;
    private Texture camionetaDerecha;
    private Texture camionetaIzquierda;
    private Texture[] barraAlmacen;
    private Texture[] barraVida;

    private Rectangle camioneta;
    private boolean miraDerecha = true;
    private final Array<Paquete> paquetes = new Array<>();
    private int vidas = VIDAS_INICIALES;
    private boolean terminado = false;

    private Almacen almacen;
    private Thread[] hilos;

    @Override
    public void create() {
        batch = new SpriteBatch();
        texturaPaquete = new Texture("paquete.png");
        texturaPaqueteAmarillo = new Texture("paqueteAm.png");
        camionetaDerecha = new Texture("camionetaD.png");
        camionetaIzquierda = new Texture("camionetaI.png");

        // Imágenes de la barra del almacén (0 a 5) y de la barra de vida (0 a 3)
        barraAlmacen = new Texture[Almacen.CAPACIDAD + 1];
        for (int i = 0; i < barraAlmacen.length; i++) {
            barraAlmacen[i] = new Texture("almacen-" + i + ".png");
        }
        barraVida = new Texture[VIDAS_INICIALES + 1];
        for (int i = 0; i < barraVida.length; i++) {
            barraVida[i] = new Texture("vida-" + i + ".png");
        }

        camioneta = new Rectangle(Gdx.graphics.getWidth() / 2f - 64, 0, 128, 128);

        // Creamos el almacén y lanzamos los dos productores y el consumidor
        almacen = new Almacen();
        hilos = new Thread[] {
            new Thread(new Productor(almacen)),
            new Thread(new ProductorAmarillo(almacen)),
            new Thread(new Consumidor(almacen, this))
        };
        for (Thread hilo : hilos) {
            hilo.start();
        }
    }

    // Lo llama el consumidor: crea un paquete arriba en una posición aleatoria
    public void lanzarPaquete(boolean amarillo) {
        if (terminado) return;
        float x = ThreadLocalRandom.current().nextInt(0, Gdx.graphics.getWidth() - Paquete.TAMANO);
        Texture textura = amarillo ? texturaPaqueteAmarillo : texturaPaquete;
        paquetes.add(new Paquete(textura, x, Gdx.graphics.getHeight()));
    }

    @Override
    public void render() {
        if (terminado) return;
        float delta = Gdx.graphics.getDeltaTime();

        moverCamioneta(delta);
        moverPaquetes(delta);

        // Si no quedan vidas, cerramos el juego
        if (vidas == 0) {
            finalizarJuego();
            return;
        }

        dibujar();
    }

    // Mueve la camioneta con las flechas sin salirse de la pantalla
    private void moverCamioneta(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            camioneta.x -= VELOCIDAD_CAMIONETA * delta;
            miraDerecha = false;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            camioneta.x += VELOCIDAD_CAMIONETA * delta;
            miraDerecha = true;
        }
        camioneta.x = Math.max(0, Math.min(camioneta.x, Gdx.graphics.getWidth() - camioneta.width));
    }

    // Hace caer los paquetes: si la camioneta lo coge desaparece, si toca el suelo se pierde una vida
    private void moverPaquetes(float delta) {
        for (int i = paquetes.size - 1; i >= 0; i--) {
            Paquete paquete = paquetes.get(i);
            paquete.caer(delta);

            if (paquete.getCaja().overlaps(camioneta)) {
                paquetes.removeIndex(i);
            } else if (paquete.tocaSuelo()) {
                paquetes.removeIndex(i);
                vidas--;
            }
        }
    }

    private void dibujar() {
        ScreenUtils.clear(0.6f, 0.8f, 1f, 1f);
        int alto = Gdx.graphics.getHeight();
        int ancho = Gdx.graphics.getWidth();

        batch.begin();
        // Barra del almacén arriba a la izquierda y barra de vida arriba a la derecha
        batch.draw(barraAlmacen[almacen.getCantidad()], 10, alto - 58, 256, 48);
        batch.draw(barraVida[vidas], ancho - 266, alto - 74, 256, 64);

        Texture texturaCamioneta = miraDerecha ? camionetaDerecha : camionetaIzquierda;
        batch.draw(texturaCamioneta, camioneta.x, camioneta.y, camioneta.width, camioneta.height);

        for (Paquete paquete : paquetes) {
            Rectangle caja = paquete.getCaja();
            batch.draw(paquete.getTextura(), caja.x, caja.y, caja.width, caja.height);
        }
        batch.end();
    }

    // Final ordenado: interrumpir hilos, liberar recursos y cerrar
    private void finalizarJuego() {
        terminado = true;
        for (Thread hilo : hilos) {
            hilo.interrupt();
        }
        dispose();
        Gdx.app.exit();
    }

    @Override
    public void dispose() {
        // Evitamos liberar dos veces (Gdx.app.exit también llama a dispose)
        if (batch == null) return;
        for (Thread hilo : hilos) {
            hilo.interrupt();
        }
        batch.dispose();
        texturaPaquete.dispose();
        texturaPaqueteAmarillo.dispose();
        camionetaDerecha.dispose();
        camionetaIzquierda.dispose();
        for (Texture textura : barraAlmacen) textura.dispose();
        for (Texture textura : barraVida) textura.dispose();
        batch = null;
    }
}
