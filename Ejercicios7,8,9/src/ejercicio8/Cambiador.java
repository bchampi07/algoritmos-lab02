package ejercicio8;

public class Cambiador {

    // Método genérico
    public static <T> void swap(T[] arreglo, int i, int j) {

        if (arreglo == null) {
            throw new IllegalArgumentException("El arreglo no puede ser null");
        }

        // Validación de índices
        if (i < 0 || j < 0 || i >= arreglo.length || j >= arreglo.length) {
            throw new IndexOutOfBoundsException("Índices fuera de rango");
        }

        // Intercambio
        T temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }
}