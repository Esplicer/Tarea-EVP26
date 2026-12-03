package es.gva.edu.vilaperez.e.tareaevp26;

/**
 * Figura geométrica de tipo círculo.
 * @author Eduardo Vilá Pérez
 */
public class Circulo implements Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = Math.max(0, radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = Math.max(0, radio);
    }

    @Override
    public String toString() {
        return "Circulo{" + "radio=" + radio + '}';
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
