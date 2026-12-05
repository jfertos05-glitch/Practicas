package Bermudito.PooBoletin2;
import POO.Ejercicio5.Pizza;

public class pooEj2 {
    public static void main(String[] args) {
        PlacaBase p1 = new PlacaBase("Asus", "alguno", "m2");
        Microprocesador m1 = new Microprocesador("Intel", "i7-14700", 10, 20, "m2");
        DiscoDuro d1 = new DiscoDuro("Gigabyte","m.2",1000);
        TarjetaGrafica t1 = new TarjetaGrafica("Nvidia", "GTX4060", 21, 21,200);
        Equipo e1 = new Equipo(p1,m1,d1,t1);
        System.out.println(e1);
    }
}
