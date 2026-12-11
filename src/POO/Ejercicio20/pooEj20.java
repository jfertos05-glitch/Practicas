package POO.Ejercicio20;
import POO.Ejercicio19.Gato;

public class pooEj20 {
    public static void main(String[] args) {

        Gato[] gatito = new Gato[4];

        gatito[0] = new Gato("Michi", "blanco", "macho");
        gatito[1] = new Gato("Luna", "negro", "hembra");
        gatito[2] = new Gato("Simba", "marrón", "macho");
        gatito[3] = new Gato("Garfield", "naranja", "macho");

        System.out.println("LISTA DE GATOS");

        for (int i = 0; i < gatito.length; i++) {
            System.out.println(gatito[i]);
        }
    }
}
