package ejercicio7;

import java.util.ArrayList;

public class Cajoneria<T> {

    private ArrayList<Caja<T>> lista = new ArrayList<>();

    public void addCaja(Caja<T> caja) {
        lista.add(caja);
    }

    // Buscar un elemento 
    public ResultadoBusqueda search(T elemento) {
        for (int i = 0; i < lista.size(); i++) {
            Caja<T> caja = lista.get(i);
            if (caja.getObjeto().equals(elemento)) {
                return new ResultadoBusqueda(i, caja.getColor());
            }
        }
        return null;
    }

    // Eliminar un elemento 
    public T delete(T elemento) {
        for (int i = 0; i < lista.size(); i++) {
            Caja<T> caja = lista.get(i);
            if (caja.getObjeto().equals(elemento)) {
                T eliminado = caja.getObjeto();
                lista.remove(i);
                return eliminado;
            }
        }
        return null;
    }

    // Contar ocurrencias
    public int contar(T elemento) {
        int count = 0;
        for (Caja<T> caja : lista) {
            if (caja.getObjeto().equals(elemento)) {
                count++;
            }
        }
        return count;
    }

    // Reporte 
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nPosición | Color Caja | Objeto\n");

        for (int i = 0; i < lista.size(); i++) {
            Caja<T> caja = lista.get(i);
            sb.append((i + 1) + " | " + caja.getColor() + " | " + caja.getObjeto() + "\n");
        }
        return sb.toString();
    }
}