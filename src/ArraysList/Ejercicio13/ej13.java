package ArraysList.Ejercicio13;

import java.util.ArrayList;
import java.util.Scanner;

public class ej13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Articulo> almacen = new ArrayList<>();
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

                    almacen.add(new Articulo(codigo, descripcion, compra, venta, stock));

                    System.out.println("Artículo añadido.");

                    break;

                case 3:
                    System.out.print("Código del artículo: ");
                    int codigoBorrar = sc.nextInt();

                    boolean borrado = false;

                    for (int i = 0; i < almacen.size(); i++) {

                        if (almacen.get(i) != null && almacen.get(i).getCodigo() == codigoBorrar) {
                            almacen.set(i, null);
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

                    double subtotal = 0;

                    String factura = "\n========== FACTURA ==========\n";

                    int codigoVenta = -1;
                    int cantidadVenta;

                    while (codigoVenta != 0) {

                        System.out.print("Código del artículo (0 para terminar): ");
                        codigoVenta = sc.nextInt();

                        if (codigoVenta != 0) {

                            Articulo articuloEncontrado = null;

                            // Buscamos el artículo
                            for (Articulo a : almacen) {

                                if (a != null && a.getCodigo() == codigoVenta) {
                                    articuloEncontrado = a;
                                    break;
                                }
                            }

                            // Comprobamos si existe
                            if (articuloEncontrado == null) {

                                System.out.println("Artículo no encontrado.");

                            } else {

                                System.out.print("Cantidad que desea comprar: ");
                                cantidadVenta = sc.nextInt();

                                if (cantidadVenta <= 0) {

                                    System.out.println("Cantidad incorrecta.");

                                } else if (cantidadVenta > articuloEncontrado.getStock()) {

                                    System.out.println("No hay suficiente stock.");

                                } else {

                                    // Calculamos el importe
                                    double importe = articuloEncontrado.getPrecioVenta() * cantidadVenta;

                                    // Actualizamos el stock
                                    articuloEncontrado.setStock(
                                            articuloEncontrado.getStock() - cantidadVenta
                                    );

                                    // Añadimos el artículo a la factura
                                    factura += "\nCódigo: " + articuloEncontrado.getCodigo();
                                    factura += "\nDescripción: " + articuloEncontrado.getDescripcion();
                                    factura += "\nCantidad: " + cantidadVenta;
                                    factura += "\nPrecio unitario: " + articuloEncontrado.getPrecioVenta() + " €";
                                    factura += "\nImporte: " + String.format("%.2f", importe) + " €";
                                    factura += "\n----------------------------";

                                    // Sumamos al subtotal
                                    subtotal += importe;

                                    System.out.println("Artículo añadido a la venta.");
                                }
                            }
                        }
                    }

                    // Calculamos y mostramos la factura
                    if (subtotal > 0) {

                        double iva = subtotal * 0.21;
                        double total = subtotal + iva;

                        factura += "\n\nSubtotal: " + String.format("%.2f", subtotal) + " €";
                        factura += "\nIVA (21%): " + String.format("%.2f", iva) + " €";
                        factura += "\nTOTAL: " + String.format("%.2f", total) + " €";
                        factura += "\n============================";

                        System.out.println(factura);

                    } else {

                        System.out.println("No se ha realizado ninguna venta.");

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
