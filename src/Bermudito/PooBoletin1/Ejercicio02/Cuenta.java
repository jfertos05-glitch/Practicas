package Bermudito.PooBoletin1.Ejercicio02;

public class Cuenta {
    private double saldo;
    private int cantidadOperaciones = 0;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getCantidadOperaciones() {
        return cantidadOperaciones;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void ingresar (double cantidad){
        this.saldo += cantidad;
        this.cantidadOperaciones++;
    }

    public void retirar (double cantidad){
        this.saldo -= cantidad;
        this.cantidadOperaciones++;
    }

    public void getSaldoCantidad() {
        System.out.println("El saldo es " + getSaldo() + (" y la cantidad de operaciones realizadas son " + getCantidadOperaciones()));
    }
}
