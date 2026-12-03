package es.gva.edu.vilaperez.e.tareaevp26;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Cuadrado.java
 * @author Eduardo Vilá Pérez
 */
public class CuadradoTest {
    private static Cuadrado c0;
    private static Cuadrado c1;
    private static Cuadrado c8;
    private static Cuadrado cn5;

    @BeforeAll
    public static void setUpClass() {
        c0 = new Cuadrado(0);
        c1 = new Cuadrado(1);
        c8 = new Cuadrado(8);
        cn5 = new Cuadrado(-5);
    }

    @Test
    public void testGetLado() {
        assertEquals(0, c0.getLado());
        assertEquals(1, c1.getLado());
        assertEquals(8, c8.getLado());
        assertEquals(0, cn5.getLado());
    }

    @Test
    public void testSetLado() {
        Cuadrado c = new Cuadrado(3);
        c.setLado(10);
        assertEquals(10, c.getLado());
        c.setLado(-4);
        assertEquals(0, c.getLado());
    }

    @Test
    public void testToString() {
        assertEquals("Cuadrado{lado=8}", c8.toString());
    }

    @Test
    public void testCalcularArea() {
        assertEquals(0.0, c0.calcularArea(), 0);
        assertEquals(1.0, c1.calcularArea(), 0);
        assertEquals(64.0, c8.calcularArea(), 0);
        assertEquals(0.0, cn5.calcularArea(), 0);
    }

    @Test
    public void testCalcularPerimetro() {
        assertEquals(0.0, c0.calcularPerimetro(), 0);
        assertEquals(4.0, c1.calcularPerimetro(), 0);
        assertEquals(32.0, c8.calcularPerimetro(), 0);
        assertEquals(0.0, cn5.calcularPerimetro(), 0);
    }
}
