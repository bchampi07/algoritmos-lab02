package actividades_ejercicios01_02;

public class TestGen {

    public static <T> boolean exist(T[] arreglo, T elemento) {
        for (T item: arreglo) {

            if(item.equals(elemento)){
                return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        // PRUEBA  UNO -> STRING
        String[] v = {"Perez", "Sanchez", "Rodriguez"};

        // PRUEBA DOS -> INTEGER
        Integer[] w = {12,34,56};

        System.out.println(exist(v,"Sanchez"));
        System.out.println(exist(w,34));
        // System.out.println(exist(w,"salas"));

        Chocolatina[] chocolates = {
                new Chocolatina("Milka"),
                new Chocolatina("Sublime"),
                new Chocolatina("Princesa"),
        };

        System.out.println(exist(chocolates,new Chocolatina("Milka")));

        Golosina[] golosinas = {
                new Golosina("Gomita",10.2),
                new Golosina("fruna", 1.2),
                new Golosina("Chupetin",5.2),
        };

        System.out.println(exist(golosinas,new Golosina("fruna",1.2)));
    }
}
