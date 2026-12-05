package Bermudito.PooBoletin3;

public class pooEj01 {
    public static void main(String[] args) {
        Juego juego = new Juego();

        System.out.println("=== 1. BARAJA INICIAL (ORDENADA) ===");
        juego.mostrarBaraja();
        juego.cartasRestantes();

        System.out.println("\n=== 2. BARAJAMOS EL MAZO ===");
        juego.barajar();
        juego.mostrarBaraja();

        System.out.println("\n=== 3. REPARTIMOS (3 jugadores, 4 cartas cada uno) ===");
        juego.repartir(3, 4);
        juego.cartasRestantes();

        System.out.println("\n=== 4. PROBAMOS EL ERROR (10 jugadores, 5 cartas cada uno) ===");
        juego.repartir(10, 5);
        juego.cartasRestantes();
    }
}
