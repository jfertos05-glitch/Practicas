package ArraysList.Ejercicio5;
import java.util.ArrayList;
import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList <Disco> discos = new ArrayList<>();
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
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    boolean repetido = false;

                    for (Disco disk : discos) {
                        if (disk != null && disk.getCodigo() == codigo) {
                            repetido = true;
                            break;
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

                    discos.add(new Disco(codigo, autor, titulo, genero, duracion));
                    break;

                case 2:
                    System.out.print("Introduce el código: ");
                    int codigoBorrar = sc.nextInt();

                    boolean encontrado = false;

                    for (Disco disk : discos) {
                        if (disk != null && disk.getCodigo() == codigoBorrar) {
                            discos.remove(disk);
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

                                for (Disco disk : discos) {
                                    if (disk != null) {
                                        System.out.println(disk);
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
