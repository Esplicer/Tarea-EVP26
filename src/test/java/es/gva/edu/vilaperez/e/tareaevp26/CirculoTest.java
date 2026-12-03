package es.gva.edu.vilaperez.e.tareaevp26;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Circulo.java
 * @author Eduardo Vilá Pérez
 */
public class CirculoTest {
    private final Circulo c1 = new Circulo(1);
    private final Circulo c5 = new Circulo(5);
    private final Circulo cn2 = new Circulo(-2);

    @Test
    public void testSetRadio() {
        Circulo c = new Circulo(1);
        c.setRadio(7);
        assertEquals(7.0, c.getRadio(), 0);
        c.setRadio(-4);
        assertEquals(0.0, c.getRadio(), 0);
    }

    @Test
    public void testCalcularArea() {
        assertEquals(Math.PI, c1.calcularArea(), 0.0001);
        assertEquals(78.5398, c5.calcularArea(), 0.0001);
    }

    @Test
    public void testCalcularPerimetro() {
        assertEquals(31.4159, c5.calcularPerimetro(), 0.0001);
    }

    @Test
    public void testRadioNegativo() {
        assertEquals(0.0, cn2.getRadio(), 0);
        assertEquals(0.0, cn2.calcularArea(), 0);
    }
}
