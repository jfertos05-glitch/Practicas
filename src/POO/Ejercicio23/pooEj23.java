package POO.Ejercicio23;
import java.util.Scanner;

public class pooEj23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Articulo[] almacen = new Articulo[100];

        int opcion;

        do {

            System.out.println("\n===== GESTISIMAL =====");
            System.out.println("1. Listado");
            System.out.println("2. Alta");
            System.out.println("3. Baja");
            System.out.println("4. Modificación");
            System.out.println("5. Entrada de mercancía");
            System.out.println("6. Salida de mercancía");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

        } while (opcion != 7);
    }
}
