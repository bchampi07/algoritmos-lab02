package ejercicio9;

import java.util.ArrayList;

public class PowerStation<T extends Cargable> {

    private ArrayList<T> dispositivos;

    public PowerStation() {
        dispositivos = new ArrayList<>();
    }

    // Agregar dispositivo
    public void conectar(T dispositivo) {
        dispositivos.add(dispositivo);
    }

    // Calcular consumo total
    public double calcularConsumoTotal() {
        double total = 0;
        for (T d : dispositivos) {
            total += d.getConsumoVatios();
        }
        return total;
    }

    // Buscar dispositivo usando equals
    public int buscarDispositivo(T prototipo) {
        return dispositivos.indexOf(prototipo);
    }

    // Mostrar reporte
    public void mostrarReporte() {
        System.out.println("=== REPORTE DE DISPOSITIVOS ===");
        for (int i = 0; i < dispositivos.size(); i++) {
            T d = dispositivos.get(i);
            System.out.println("Posición: " + i +
                               " | Consumo: " + d.getConsumoVatios() + "W" +
                               " | Batería: " + d.getNivelBateria() + "%");
        }
        System.out.println("===============================");
    }
}