package ArraysList.Ejercicio7;
import java.util.ArrayList;
import java.util.Scanner;

public class ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] valores = {"1 céntimo", "2 céntimos", "5 céntimos", "10 céntimos", "25 céntimos", "50 céntimos", "1 euro", "2 euros"};
        String[] tipos = {"cara", "cruz"};
        ArrayList<Moneda> secuencia = new ArrayList<>();

        while (secuencia.size() < 6) {

            System.out.print("¿Quieres imprimir una moneda? (S/N): ");
            String opcion = sc.nextLine();

            if (opcion.equals("S")) {
                int numAleatorio1 = (int)(Math.random()*8);
                int numAleatorio2 = (int)(Math.random()*2);

                if (secuencia.isEmpty()) {
                    secuencia.add(new Moneda(valores[numAleatorio1], tipos[numAleatorio2]));
                } else if (valores[numAleatorio1].equals(secuencia.get(secuencia.size()-1).getValor()) || tipos[numAleatorio2].equals(secuencia.get(secuencia.size()-1).getTipo())) {
                    secuencia.add(new Moneda(valores[numAleatorio1], tipos[numAleatorio2]));
                }
            } else {
                break;
            }

            if (secuencia.size() == 6) {
                System.out.println(secuencia);
            }
        }
    }
}
