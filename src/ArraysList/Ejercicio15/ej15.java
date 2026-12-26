package ArraysList.Ejercicio15;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ej15 {
    public static void main(String[] args) {

        HashMap<String, Double> producto = new HashMap<>();
        producto.put("avena", 2.21);
        producto.put("garbanzos", 2.39);
        producto.put("tomate", 1.59);
        producto.put("jengibre", 3.13);
        producto.put("quinoa", 4.50);
        producto.put("guisantes", 1.60);

        ArrayList<String> listaProductos = new ArrayList<>();
        ArrayList<Integer> cantidadProductos = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        String respuesta = "";

        while (!respuesta.equals("fin")) {

            System.out.println("Que quiere hacer: ");
            System.out.println("1 - Ver productos disponibles");
            System.out.println("2 - Comprar");
            System.out.println("3 - Salir");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    for (HashMap.Entry<String, Double> a : producto.entrySet()) {
                        System.out.print(a.getKey());
                        System.out.println(" - " + a.getValue() + "$");
                    }
                    break;

                case 2:
                    boolean coincidencia = false;

                    System.out.print("Que producto quiere comprar: ");
                    String productoAComprar = sc.nextLine();

                    if (producto.containsKey(productoAComprar)) {
                        coincidencia = true;
                    }

                    if (coincidencia) {
                        System.out.println("Producto encontrado");
                    } else {
                        System.out.println("Producto no encontrado");
                        break;
                    }

                    System.out.print("Que cantidad: ");
                    int cantidadProducto = sc.nextInt();

                    if (cantidadProducto > 0) {
                        coincidencia = false;

                        for (String a: listaProductos) {
                            if (productoAComprar.equals(a)) {
                                int indice = listaProductos.indexOf(a);
                                cantidadProductos.set(indice, cantidadProductos.get(indice) + cantidadProducto);
                                coincidencia = true;
                                break;
                            }
                        }

                        if (!coincidencia) {
                            listaProductos.add(productoAComprar);
                            cantidadProductos.add(cantidadProducto);
                        }

                        System.out.println("Producto añadido correctamente");

                    } else {
                        System.out.println("Cantidad invalida");
                        break;
                    }
                    break;

                case 3:
                    respuesta = "fin";
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }

        System.out.print("¿Usted tiene un código de descuento?: ");
        String codigoDescuento = sc.nextLine();

        if (!listaProductos.isEmpty() && codigoDescuento.equals("ECODTO")) {

            System.out.printf("%-12s %-8s %-10s %-8s%n", "Producto", "Precio", "Cantidad", "Subtotal");

            double precioCompra = 0;
            double precioCompraTotal = 0;

            for (int i = 0; i < listaProductos.size(); i++) {
                precioCompra = producto.get(listaProductos.get(i)) * cantidadProductos.get(i);
                System.out.printf("%-12s %-8s %-10s %-8s%n", listaProductos.get(i), producto.get(listaProductos.get(i)), cantidadProductos.get(i), precioCompra);
                precioCompraTotal += precioCompra;
            }

            System.out.println("Total: " + precioCompraTotal + "$");

        } else if (!listaProductos.isEmpty()) {
            System.out.printf("%-12s %-8s %-10s %-8s%n", "Producto", "Precio", "Cantidad", "Subtotal");

            double precioCompra = 0;
            double precioCompraTotal = 0;

            for (int i = 0; i < listaProductos.size(); i++) {
                precioCompra = producto.get(listaProductos.get(i)) * cantidadProductos.get(i);
                System.out.printf("%-12s %-8s %-10s %-8s%n", listaProductos.get(i), producto.get(listaProductos.get(i)), cantidadProductos.get(i), precioCompra);
                precioCompraTotal += precioCompra;
            }

            System.out.println("Descuento: " + precioCompraTotal*0.9 + "$");

            System.out.println("Total: " + precioCompraTotal*0.9 + "$");
        }
    }
}
