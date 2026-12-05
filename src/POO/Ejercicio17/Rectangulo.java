package POO.Ejercicio17;

public class Rectangulo {
    protected int RAltura;
    protected int RAnchura;

    public Rectangulo(int altura, int anchura) {
        this.RAltura = altura;
        this.RAnchura = anchura;
    }

    public void getRectangulosCreados() {

        for (int i = 0; i < this.RAltura; i++) {
            for (int j = 0; j < this.RAnchura; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

}