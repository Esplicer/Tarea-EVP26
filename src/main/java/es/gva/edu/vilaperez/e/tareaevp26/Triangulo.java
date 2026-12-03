package es.gva.edu.vilaperez.e.tareaevp26;

/**
 * Triángulo rectángulo definido por sus dos catetos.
 * @author Eduardo Vilá Pérez
 */
public class Triangulo implements Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = Math.max(0, base);
        this.altura = Math.max(0, altura);
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    /** Teorema de Pitágoras a partir de los dos catetos. */
    public double getHipotenusa() {
        return Math.hypot(base, altura);
    }

    @Override
    public String toString() {
        return "Triangulo{" + "base=" + base + ", altura=" + altura + '}';
    }

    @Override
    public double calcularArea() {
        return base * altura / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base + altura + getHipotenusa();
    }
}
