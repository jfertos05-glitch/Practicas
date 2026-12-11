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

            switch (opcion) {

                case 1:
                    System.out.println("\nLISTADO DE ARTÍCULOS");
                    for (Articulo a : almacen) {
                        if (a != null) {
                            System.out.println(a);
                        }
                    }
                    break;

                case 2:
                    int posicion = -1;

                    for (int i = 0; i < almacen.length; i++) {
                        if (almacen[i] == null) {
                            posicion = i;
                            break;
                        }
                    }

                    if (posicion == -1) {
                        System.out.println("Almacén lleno.");
                        break;
                    }

                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    boolean existe = false;

                    for (Articulo a : almacen) {
                        if (a != null && a.getCodigo() == codigo) {
                            existe = true;
                        }
                    }

                    if (existe) {
                        System.out.println("El código ya existe.");
                        break;
                    }

                    System.out.print("Descripción: ");
                    String descripcion = sc.nextLine();

                    System.out.print("Precio de compra: ");
                    double compra = sc.nextDouble();

                    System.out.print("Precio de venta: ");
                    double venta = sc.nextDouble();

                    System.out.print("Stock inicial: ");
                    int stock = sc.nextInt();

                    if (compra < 0 || venta < 0 || stock < 0) {
                        System.out.println("Los valores no pueden ser negativos.");
                        break;
                    }

                    almacen[posicion] = new Articulo(codigo, descripcion, compra, venta, stock);

                    System.out.println("Artículo añadido.");

                    break;

                case 3:
                    System.out.print("Código del artículo: ");
                    int codigoBorrar = sc.nextInt();

                    boolean borrado = false;

                    for (int i = 0; i < almacen.length; i++) {

                        if (almacen[i] != null && almacen[i].getCodigo() == codigoBorrar) {
                            almacen[i] = null;
                            borrado = true;
                            break;
                        }
                    }

                    if (borrado) {
                        System.out.println("Artículo eliminado.");
                    } else {
                        System.out.println("Artículo no encontrado.");
                    }
                    break;

                case 4:

                    System.out.print("Código del artículo: ");
                    int codigoModificar = sc.nextInt();
                    sc.nextLine();

                    boolean modificado = false;

                    for (Articulo a : almacen) {

                        if (a != null &&
                                a.getCodigo() == codigoModificar) {

                            System.out.print("Nueva descripción: ");
                            a.setDescripcion(sc.nextLine());

                            System.out.print("Nuevo precio de compra: ");
                            a.setPrecioCompra(sc.nextDouble());

                            System.out.print("Nuevo precio de venta: ");
                            a.setPrecioVenta(sc.nextDouble());

                            modificado = true;
                            break;
                        }
                    }

                    if (modificado) {
                        System.out.println("Artículo modificado.");
                    } else {
                        System.out.println("Artículo no encontrado.");
                    }

                    break;

                case 5:
                    System.out.print("Código del artículo: ");
                    int codigoEntrada = sc.nextInt();

                    System.out.print("Cantidad que entra: ");
                    int cantidadEntrada = sc.nextInt();

                    boolean entradaEncontrada = false;

                    for (Articulo a : almacen) {

                        if (a != null && a.getCodigo() == codigoEntrada) {

                            if (cantidadEntrada > 0) {
                                a.setStock(a.getStock() + cantidadEntrada);
                                System.out.println("Stock actualizado.");
                            } else {
                                System.out.println("Cantidad incorrecta.");
                            }

                            entradaEncontrada = true;
                            break;
                        }
                    }

                    if (!entradaEncontrada) {
                        System.out.println("Artículo no encontrado.");
                    }
                    break;

                case 6:

                    System.out.print("Código del artículo: ");
                    int codigoSalida = sc.nextInt();

                    System.out.print("Cantidad que sale: ");
                    int cantidadSalida = sc.nextInt();

                    boolean salidaEncontrada = false;

                    for (Articulo a : almacen) {

                        if (a != null && a.getCodigo() == codigoSalida) {

                            if (a.getStock()- cantidadSalida >= 0) {
                                a.setStock(a.getStock() - cantidadSalida);
                                System.out.println("Stock actualizado.");
                            } else {
                                System.out.println("No hay suficiente stock o la cantidad es incorrecta.");
                            }

                            salidaEncontrada = true;
                            break;
                        }
                    }

                    if (!salidaEncontrada) {
                        System.out.println("Artículo no encontrado.");
                    }
                    break;

                case 7:
                    System.out.println("Saliendo de GESTISIMAL...");
                    break;

                default:

                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 7);
    }
}
