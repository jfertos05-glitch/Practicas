package POO.Ejercicio15;

import POO.Ejercicio14.FichaDomino;

public class pooEj15 {
    public static void main(String[] args) {
        FichaDomino f1 = new FichaDomino((int)(Math.random())*10, (int)(Math.random())*10);
        FichaDomino f2 = new FichaDomino(f1.getLado2(), (int)(Math.random())*10);
        FichaDomino f3 = new FichaDomino(f2.getLado2(), (int)(Math.random())*10);
        FichaDomino f4 = new FichaDomino(f3.getLado2(), (int)(Math.random())*10);
        FichaDomino f5 = new FichaDomino(f4.getLado2(), (int)(Math.random())*10);
        FichaDomino f6 = new FichaDomino(f5.getLado2(), (int)(Math.random())*10);
        FichaDomino f7 = new FichaDomino(f6.getLado2(), (int)(Math.random())*10);
        FichaDomino f8 = new FichaDomino(f7.getLado2(), (int)(Math.random())*10);

        System.out.println(f1.encaja(f2));
        System.out.println(f2.encaja(f3));
        System.out.println(f3.encaja(f4));
        System.out.println(f4.encaja(f5));
        System.out.println(f5.encaja(f6));
        System.out.println(f6.encaja(f7));
        System.out.println(f7.encaja(f8));

    }
}