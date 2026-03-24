package ejercicio7;

public class ResultadoBusqueda {

    private int posicion;
    private String color;

    public ResultadoBusqueda(int posicion, String color) {
        this.posicion = posicion;
        this.color = color;
    }

    public int getPosicion() {
        return posicion;
    }

    public String getColor() {
        return color;
    }
}