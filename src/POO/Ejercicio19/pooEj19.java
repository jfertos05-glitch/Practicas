package POO.Ejercicio19;
import java.util.Scanner;

public class pooEj19 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Gato[] gatito = new Gato[4];

        for (int i = 0; i < gatito.length; i++) {

            gatito[i] = new Gato();

            System.out.println("Gato " + (i + 1));

            System.out.print("Nombre: ");
            gatito[i].setNombre(sc.nextLine());

            System.out.print("Color: ");
            gatito[i].setColor(sc.nextLine());

            System.out.print("Sexo: ");
            gatito[i].setSexo(sc.nextLine());
        }

        System.out.println("\nLISTA DE GATOS");

        for (int i = 0; i < gatito.length; i++) {
            System.out.println(gatito[i]);
        }

        sc.close();
    }
}
