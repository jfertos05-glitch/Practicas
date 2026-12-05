package Bermudito.PooBoletin3;
import java.util.ArrayList;
import java.util.Collections;

public class Juego {
    private ArrayList<Carta> c = new ArrayList<Carta>();

    public Juego() {
        String[] palos = {"Oros", "Copas", "Espadas", "Bastos"};
        String[] numeros = {"1", "2", "3", "4", "5", "6", "7", "Sota", "Caballo", "Rey"};

        for (String palo : palos) {
            for (String numero : numeros) {
                c.add(new Carta(palo, numero));
            }
        }
    }

    public void mostrarBaraja() {
        for (Carta carta : c) {
            System.out.println(carta);
        }
    }

    public void barajar() {
        Collections.shuffle(c);
    }

    public void repartir(int numJugadores, int numCartas) {
        int totalCartas = numJugadores * numCartas;

        if (totalCartas <= c.size()) {
            for (int i = 0; i < numJugadores; i++) {
                for (int j = 0; j < numCartas; j++) {
                    int ultimaPos = c.size() - 1;
                    System.out.println("La carta " + c.get(ultimaPos) + " ha sido entregada al jugador " + (i + 1));
                    c.remove(ultimaPos);
                }
            }
        } else {
            System.out.println("Cartas insuficientes");
        }
    }

    public void cartasRestantes() {
        System.out.println("Quedan " + c.size() + " cartas");
    }
}
