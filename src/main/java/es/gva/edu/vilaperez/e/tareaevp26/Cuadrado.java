package es.gva.edu.vilaperez.e.tareaevp26;

/**
 * Figura geométrica de tipo cuadrado.
 * @author Eduardo Vilá Pérez
 */
public class Cuadrado implements Figura {
    private int lado;

    public Cuadrado(int lado) {
        this.lado = Math.max(0, lado);
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = Math.max(0, lado);
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}
