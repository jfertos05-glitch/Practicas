package POO.Ejercicio22;
import POO.Ejercicio21.Disco;
import java.util.Scanner;

public class pooEj22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Disco[] discos = new Disco[10];
        int opcion;

        do {
            System.out.println("\nCOLECCIÓN DE DISCOS");
            System.out.println("1. Nuevo disco");
            System.out.println("2. Borrar disco");
            System.out.println("3. Listado");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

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
                        System.out.println("No hay espacio disponible.");
                        break;
                    }

                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    boolean repetido = false;

                    for (int i = 0; i < discos.length; i++) {
                        if (discos[i] != null && discos[i].getCodigo() == codigo) {
                            repetido = true;
                        }
                    }

                    if (repetido) {
                        System.out.println("El código ya existe.");
                        break;
                    }

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Género: ");
                    String genero = sc.nextLine();

                    System.out.print("Duración: ");
                    int duracion = sc.nextInt();

                    discos[posicion] = new Disco(codigo, autor, titulo, genero, duracion);
                    System.out.println("Disco añadido correctamente.");
                    break;

                case 2:
                    System.out.print("Introduce el código: ");
                    int codigoBorrar = sc.nextInt();

                    boolean encontrado = false;

                    for (int i = 0; i < discos.length; i++) {

                        if (discos[i] != null && discos[i].getCodigo() == codigoBorrar) {
                            discos[i] = null;
                            encontrado = true;
                            break;
                        }
                    }

                    if (encontrado) {
                        System.out.println("Disco eliminado.");
                    } else {
                        System.out.println("El código no existe.");
                    }
                    break;

                case 3:

                    int opcionListado;

                    do {
                        System.out.println("\nSUBMENÚ LISTADO");
                        System.out.println("1. Listado completo");
                        System.out.println("2. Buscar por autor");
                        System.out.println("3. Buscar por género");
                        System.out.println("4. Buscar por duración");
                        System.out.println("5. Volver");
                        System.out.print("Opción: ");

                        opcionListado = sc.nextInt();
                        sc.nextLine();

                        switch (opcionListado) {

                            case 1:

                                for (int i = 0; i < discos.length; i++) {
                                    if (discos[i] != null) {
                                        System.out.println(discos[i]);
                                    }
                                }

                                break;

                            case 2:

                                System.out.print("Autor: ");
                                String autorBuscar = sc.nextLine();

                                for (Disco d : discos) {
                                    if (d != null &&
                                            d.getAutor().equalsIgnoreCase(autorBuscar)) {
                                        System.out.println(d);
                                    }
                                }

                                break;

                            case 3:

                                System.out.print("Género: ");
                                String generoBuscar = sc.nextLine();

                                for (Disco d : discos) {
                                    if (d != null &&
                                            d.getGenero().equalsIgnoreCase(generoBuscar)) {
                                        System.out.println(d);
                                    }
                                }

                                break;

                            case 4:

                                System.out.print("Duración mínima: ");
                                int minimo = sc.nextInt();

                                System.out.print("Duración máxima: ");
                                int maximo = sc.nextInt();

                                for (Disco d : discos) {
                                    if (d != null &&
                                            d.getDuracion() >= minimo &&
                                            d.getDuracion() <= maximo) {
                                        System.out.println(d);
                                    }
                                }

                                break;

                            case 5:
                                System.out.println("Volviendo al menú...");
                                break;

                            default:
                                System.out.println("Opción incorrecta.");
                        }

                    } while (opcionListado != 5);

                    break;

                case 4:
                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
