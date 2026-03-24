package actividades_ejercicios01_02;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static <T> void mostrarBolsa(Bolsa<T> bolsa) {
        for (T item: bolsa) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {

        Bolsa<Chocolatina> bolsaCho = new Bolsa<Chocolatina>(3);

        bolsaCho.add(new Chocolatina("Milka"));
        bolsaCho.add(new Chocolatina("ferrero"));
        bolsaCho.add(new Chocolatina("Sublime"));

        System.out.println("actividades_ejercicios01_02.Bolsa de chocolatinas");
        mostrarBolsa(bolsaCho);

        Bolsa<Golosina> bolsaGo = new Bolsa<>(3);

        bolsaGo.add(new Golosina("Frunita",5));
        bolsaGo.add(new Golosina("Chupetin",6));
        bolsaGo.add(new Golosina("Caramelo",4));

        System.out.println("actividades_ejercicios01_02.Bolsa de golosinas");
        mostrarBolsa(bolsaGo);
    }
}