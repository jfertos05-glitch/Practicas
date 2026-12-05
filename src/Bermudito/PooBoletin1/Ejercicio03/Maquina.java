package Bermudito.PooBoletin1.Ejercicio03;

public class Maquina {
    private int cafe = 50;
    private int leche = 50;
    private int vasos = 80;
    private double monedero = 100;

    public Maquina() {
    }

    public int getCafe() {
        return cafe;
    }

    public int getLeche() {
        return leche;
    }

    public int getVasos() {
        return vasos;
    }

    public double getMonedero() {
        return monedero;
    }

    public void setCafe(int cafe) {
        this.cafe = cafe;
    }

    public void setLeche(int leche) {
        this.leche = leche;
    }

    public void setVasos(int vasos) {
        this.vasos = vasos;
    }

    public void setMonedero(double monedero) {
        this.monedero = monedero;
    }

    public void llenarDispositivos(int cCafe, int cLeche, int cVasos, double cMonedero) {
        this.setCafe(this.getCafe() + cCafe);
        this.setLeche(this.getLeche() + cLeche);
        this.setVasos(this.getVasos() + cVasos);
        this.setMonedero(this.getMonedero() + cMonedero);

        System.out.println("Rellenado con exito");
    }

    public void vaciarMonedero() {
        this.monedero = 0;
    }

    public void consultarMaquina() {
        System.out.println("Hay dosis para " + getCafe());
        System.out.println("Hay dosis para " + getLeche());
        System.out.println("Hay existencias para " + getVasos());
        System.out.println("En el monedero hay " + getMonedero() + "€");
    }
    
    public void servirCafe (int tipo, double dinero) {
        if (tipo == 1 && this.getCafe() > 0 && this.monedero >= dinero-1) {
            this.setCafe(getCafe() - 1);
            this.setMonedero(getMonedero() + 1);
            System.out.println("Se ha devuelto " + (dinero-1) + "€");
            System.out.println("Producto servido");

        } else if (tipo == 2 && this.getLeche() > 0 && this.monedero >= dinero-0.8) {
            this.setLeche(getLeche() - 1);
            this.setMonedero(getMonedero() + 0.8);
            System.out.println("Se ha devuelto " + (dinero-0.8) + "€");
            System.out.println("Producto servido");
        } else if (tipo == 3 && this.getCafe() > 0 && this.getLeche() > 0 && this.monedero >= dinero-1.5) {
            this.setCafe(getCafe() - 1);
            this.setLeche(getLeche() - 1);
            this.setMonedero(getMonedero() + 1.5);
            System.out.println("Se ha devuelto " + (dinero-1.5) + "€");
            System.out.println("Producto servido");
        } else {
            System.out.println("Ha habido un error");
        }
    }
}
