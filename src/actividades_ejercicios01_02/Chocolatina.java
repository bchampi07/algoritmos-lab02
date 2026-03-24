package actividades_ejercicios01_02;

public class Chocolatina {
    private String marca;

    public Chocolatina(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Chocolatina other = (Chocolatina) obj;
        return this.marca.equals(other.marca);
    }

    @Override
    public String toString() {
        return marca;
    }
}
