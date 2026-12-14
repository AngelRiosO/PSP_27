package com.pacazon;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

// Paquete que cae desde arriba de la pantalla
public class Paquete {
    public static final int TAMANO = 64;
    private static final float VELOCIDAD = 150;

    private final Texture textura;
    private final Rectangle caja;

    public Paquete(Texture textura, float x, float y) {
        this.textura = textura;
        this.caja = new Rectangle(x, y, TAMANO, TAMANO);
    }

    // Mueve el paquete hacia abajo
    public void caer(float delta) {
        caja.y -= VELOCIDAD * delta;
    }

    // Devuelve true si el paquete ha tocado el suelo
    public boolean tocaSuelo() {
        return caja.y <= 0;
    }

    public Texture getTextura() {
        return textura;
    }

    public Rectangle getCaja() {
        return caja;
    }
}
