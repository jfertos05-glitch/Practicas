package Bermudito.Biblioteca;
import java.util.Scanner;

/*
 * EXCEPCIONES EN JAVA:
 *
 * - throw: lanza una excepción cuando ocurre un error.
 * - throws: indica que un método puede lanzar una excepción.
 * - try: contiene el código que queremos ejecutar.
 * - catch: captura la excepción si se produce un error.
 * - Exception e: guarda la excepción en una variable llamada e.
 * - e.getMessage(): obtiene el mensaje del error.
 *
 * En nuestro programa, los métodos de Biblioteca lanzan
 * las excepciones con throw y el main las recoge con try-catch.
 */

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion = 0;

        do {
            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1. Añadir socio");
            System.out.println("2. Añadir libro");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar estado");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Apellidos: ");
                        String apellidos = sc.nextLine();
                        System.out.print("DNI: ");
                        String dni = sc.nextLine();
                        biblioteca.añadirSocio(nombre, apellidos, dni);
                        break;

                    case 2:
                        System.out.print("Nombre del libro: ");
                        String nombreLibro = sc.nextLine();
                        System.out.print("Autor: ");
                        String autor = sc.nextLine();
                        System.out.print("Sinopsis: ");
                        String sinopsis = sc.nextLine();
                        System.out.print("Número de ejemplares: ");
                        int cantidad = Integer.parseInt(sc.nextLine());
                        biblioteca.añadirLibro(nombreLibro, autor, sinopsis, cantidad);
                        break;

                    case 3:
                        System.out.print("DNI del socio: ");
                        String dniPrestamo = sc.nextLine();
                        System.out.print("Nombre del libro: ");
                        String libroPrestamo = sc.nextLine();
                        System.out.print("Autor: ");
                        String autorPrestamo = sc.nextLine();
                        biblioteca.prestarLibro(dniPrestamo, libroPrestamo, autorPrestamo);
                        break;

                    case 4:
                        System.out.print("DNI del socio: ");
                        String dniDevolucion = sc.nextLine();
                        System.out.print("Nombre del libro: ");
                        String libroDevolucion = sc.nextLine();
                        System.out.print("Autor: ");
                        String autorDevolucion = sc.nextLine();
                        biblioteca.devolverLibro(dniDevolucion, libroDevolucion, autorDevolucion);
                        break;

                    case 5:
                        biblioteca.mostrarEstado();
                        break;

                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opción no válida.");

                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (opcion != 6);

        sc.close();
    }
}
