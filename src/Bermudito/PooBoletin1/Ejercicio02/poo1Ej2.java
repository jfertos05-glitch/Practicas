package Bermudito.PooBoletin1.Ejercicio02;

import java.util.Scanner;

public class poo1Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cuenta c1 = new Cuenta(1000.52);
        int opcion = 0;
        int cantidad = 0;

        do {
            System.out.println("1. Hacer un reintegro, se pedirá la cantidad a retirar.");
            System.out.println("2. Hacer un ingreso, se pedirá la cantidad a ingresar.");
            System.out.println("3. Consultar el saldo y el número de reintegros e ingresos realizados.");
            System.out.println("4. Finalizar las operaciones. Debe confirmar si realmente desea salir e informar del saldo al final de todas las operaciones.");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Por favor, indique la cantidad: ");
                cantidad = sc.nextInt();
                c1.retirar(cantidad);
            } else if (opcion == 2) {
                System.out.print("Por favor, indique la cantidad: ");
                cantidad = sc.nextInt();
                c1.ingresar(cantidad);
            } else if (opcion == 3) {
                c1.getSaldoCantidad();
            } else {
                break;
            }

        } while (opcion != 4);
    }
}
