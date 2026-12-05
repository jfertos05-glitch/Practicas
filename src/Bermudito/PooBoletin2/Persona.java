package Bermudito.PooBoletin2;
import java.time.LocalDate;

public class Persona {
    private String nombre;
    private LocalDate fechNac;
    private int dni;
    private char letraDni;
    private char sexo;
    private float altura;
    private float peso;

    public Persona(float peso, float altura, char sexo, char letraDni, int dni, LocalDate fechNac, String nombre) {
        this.peso = peso;
        this.altura = altura;
        this.sexo = sexo;
        this.letraDni = letraDni;
        this.dni = dni;
        this.fechNac = fechNac;
        this.nombre = nombre;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public char getLetraDni() {
        return letraDni;
    }

    public void setLetraDni(char letraDni) {
        this.letraDni = letraDni;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public LocalDate getFechNac() {
        return fechNac;
    }

    public void setFechNac(LocalDate fechNac) {
        this.fechNac = fechNac;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getMasaCorporal() {
        float masaCorporal = getPeso() / getAltura();
        return masaCorporal;
    }
}
