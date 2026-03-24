package ejercicio9;

public class Main {

    public static void main(String[] args) {

        PowerStation<Smartphone> zonaCelulares = new PowerStation<>();

        Smartphone s1 = new Smartphone("iPhone 15", 20.5);
        Smartphone s2 = new Smartphone("Galaxy S24", 25.0);

        zonaCelulares.conectar(s1);
        zonaCelulares.conectar(s2);

        zonaCelulares.mostrarReporte();

        System.out.println("Consumo Total: " +
                           zonaCelulares.calcularConsumoTotal() + "W");

        // Buscando un dispositivo
        Smartphone prototipo = new Smartphone("iPhone 15", 20.5);
        int pos = zonaCelulares.buscarDispositivo(prototipo);

        System.out.println("El iPhone 15 está en la posición: " + pos);
    }
}
