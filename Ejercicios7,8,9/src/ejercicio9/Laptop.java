package ejercicio9;

import java.util.Objects;

public class Laptop implements Cargable {

    private String marca;
    private double consumoVatios;
    private int nivelBateria;

    public Laptop(String marca, double consumoVatios) {
        this.marca = marca;
        this.consumoVatios = consumoVatios;
        this.nivelBateria = 100;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public double getConsumoVatios() {
        return consumoVatios;
    }

    @Override
    public int getNivelBateria() {
        return nivelBateria;
    }

    @Override
    public void cargar(int cantidad) {
        this.nivelBateria = Math.min(100, nivelBateria + cantidad);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Laptop)) return false;
        Laptop laptop = (Laptop) o;
        return Double.compare(laptop.consumoVatios, consumoVatios) == 0 &&
               Objects.equals(marca, laptop.marca);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marca, consumoVatios);
    }

    @Override
    public String toString() {
        return marca + " (" + consumoVatios + "W)";
    }
}
