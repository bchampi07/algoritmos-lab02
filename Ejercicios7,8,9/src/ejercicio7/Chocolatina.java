package ejercicio7;

import java.util.Objects;

public class Chocolatina {

    private String marca;

    public Chocolatina(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Chocolatina)) return false;
        Chocolatina c = (Chocolatina) o;
        return marca.equalsIgnoreCase(c.marca);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marca.toLowerCase());
    }

    @Override
    public String toString() {
        return marca;
    }
}
