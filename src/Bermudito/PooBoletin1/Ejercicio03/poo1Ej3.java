package Bermudito.PooBoletin1.Ejercicio03;

import java.util.Scanner;

public class poo1Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Maquina m1 = new Maquina();
        int opcion = 0;
        int cantidad = 0;
        int cantidadPagado;

        do {
            System.out.println("1. Servir café solo (1 euro)");
            System.out.println("2. Servir leche (0,8 euros)");
            System.out.println("3. Servir café con leche (1,5 euros)");
            System.out.println("4. Consultar estado máquina. Aparecen los datos de los depósitos y del monedero");
            System.out.println("5 Salir");
            opcion = sc.nextInt();


            if (opcion == 1) {
                System.out.println("¿Con que billete o meneda vas a pagar?");
                cantidadPagado = sc.nextInt();
                m1.servirCafe(1, cantidadPagado);
            } else if (opcion == 2) {
                cantidadPagado = sc.nextInt();
                m1.servirCafe(2, cantidadPagado);
            } else if (opcion == 3) {
                cantidadPagado = sc.nextInt();
                m1.servirCafe(3, cantidadPagado);
            } else if (opcion == 4){
                m1.consultarMaquina();
            } else {
                break;
            }

        } while (opcion != 5);
    }
}
