package POO.Ejercicio21;
import java.util.Scanner;

public class pooEj21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Disco[] discos = new Disco[10];
        int opcion;

        do {
            System.out.println("\nCOLECCIÓN DE DISCOS");
            System.out.println("1. Nuevo disco");
            System.out.println("2. Listar discos");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    int posicion = -1;

                    for (int i = 0; i < discos.length; i++) {
                        if (discos[i] == null) {
                            posicion = i;
                            break;
                        }
                    }

                    if (posicion == -1) {
                        System.out.println("La colección está llena.");
                    } else {

                        System.out.print("Código: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Autor: ");
                        String autor = sc.nextLine();

                        System.out.print("Título: ");
                        String titulo = sc.nextLine();

                        System.out.print("Género: ");
                        String genero = sc.nextLine();

                        System.out.print("Duración: ");
                        int duracion = sc.nextInt();

                        discos[posicion] = new Disco(codigo, autor, titulo, genero, duracion);

                        System.out.println("Disco añadido.");
                    }
                    break;

                case 2:
                    for (int i = 0; i < discos.length; i++) {
                        if (discos[i] != null) {
                            System.out.println(discos[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 3);

        sc.close();
    }
}
