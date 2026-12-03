package es.gva.edu.vilaperez.e.tareaevp26;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de la clase Triangulo.java
 * @author Eduardo Vilá Pérez
 */
public class TrianguloTest {
    private final Triangulo t34 = new Triangulo(3, 4);
    private final Triangulo tn = new Triangulo(-3, 4);

    @Test
    public void testHipotenusa() {
        assertEquals(5.0, t34.getHipotenusa(), 0.0001);
    }

    @Test
    public void testCalcularArea() {
        assertEquals(6.0, t34.calcularArea(), 0.0001);
    }

    @Test
    public void testCalcularPerimetro() {
        assertEquals(12.0, t34.calcularPerimetro(), 0.0001);
    }

    @Test
    public void testBaseNegativa() {
        assertEquals(0.0, tn.getBase(), 0);
        assertEquals(0.0, tn.calcularArea(), 0);
    }
}
