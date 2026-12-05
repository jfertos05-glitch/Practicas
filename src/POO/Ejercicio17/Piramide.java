package POO.Ejercicio17;

public class Piramide {
    protected int altura;

    public Piramide(int altura) {
        this.altura = altura;
    }

    public  void getPiramidesCreadas() {
        int espacios = altura/2 +1;
        int contador = 1;

        for (int a = 0; a < altura; a++) {
            for (int i = 0; i < espacios; i++) {
                System.out.print(" ");
            }

            for (int i = 0; i < contador; i++) {
                System.out.print("*");
            }
            contador = contador + 2;
            espacios = espacios - 1;
            System.out.println();
        }
    }

}