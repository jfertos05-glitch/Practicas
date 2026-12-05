package Bermudito.PooBoletin1.Ejercicio01;

public class Rectangulo {
    private static double longitud;
    private static double ancho;

    public Rectangulo() {
    }

    public static double getAncho() {
        return ancho;
    }

    public static double getLongitud() {
        return longitud;
    }

    public void setAnchoLongitud(double ancho, double longitud) {
        if (ancho > 0 && longitud > 0 && ancho < 21 && longitud < 21) {
            this.ancho = ancho;
            this.longitud = longitud;
        } else {
            System.out.println("Números no válidos");
        }
    }

    public static double calcularPerimetro() {
        double perimetro = getAncho()*2 + getLongitud()*2;
        return perimetro;
    }

    public static double calularArea() {
        double perimetro = getAncho() * getLongitud();
        return perimetro;
    }

}
