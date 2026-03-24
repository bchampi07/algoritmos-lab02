package ejercicio7;

public class Main {

    public static void main(String[] args) {

        // Cajonería que almacena Chocolatinas
        Cajoneria<Chocolatina> cajoneria = new Cajoneria<>();

        // Agregar chocolatinas en cajas de diferentes colores
        cajoneria.addCaja(new Caja<>("Rojo",     new Chocolatina("A")));
        cajoneria.addCaja(new Caja<>("Azul",     new Chocolatina("B")));
        cajoneria.addCaja(new Caja<>("Verde",    new Chocolatina("C")));
        cajoneria.addCaja(new Caja<>("Amarillo", new Chocolatina("A"))); // repetido
        cajoneria.addCaja(new Caja<>("Negro",    new Chocolatina("E")));

        // Mostrar cajonería
        System.out.println(cajoneria);

        // Buscar
        Chocolatina buscar = new Chocolatina("A");
        ResultadoBusqueda r = cajoneria.search(buscar);

        if (r != null) {
            System.out.println("Encontrada en posición " + (r.getPosicion() + 1) +
                               " en caja color " + r.getColor());
        } else {
            System.out.println("No se encontró la chocolatina.");
        }

        // Contar repeticiones
        int rep = cajoneria.contar(buscar);
        System.out.println("Repeticiones de 'A': " + rep);

        // Eliminar una 'Milka'
        Chocolatina eliminado = cajoneria.delete(buscar);
        System.out.println("Eliminado: " + eliminado);

        // Mostrar estado final
        System.out.println(cajoneria);
    }
}