package Bermudito.PooBoletin1.Ejercicio01;

public class poo1Ej1 {
    public static void main(String[] args) {
        Rectangulo rec1 = new Rectangulo();

        rec1.setAnchoLongitud(20,19);
        System.out.println(rec1.getAncho());
        System.out.println(rec1.getLongitud());

        System.out.println(rec1.calularArea());
        System.out.println(rec1.calcularPerimetro());

    }
}
