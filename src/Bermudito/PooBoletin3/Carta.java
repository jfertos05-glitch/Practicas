package Bermudito.PooBoletin3;

public class Carta {
    private String palo;
    private String cadena;

    public Carta(String palo, String cadena) {
        this.palo = palo;
        this.cadena = cadena;
    }

    public String getPalo() {
        return palo;
    }

    public void setPalo(String palo) {
        this.palo = palo;
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }

    @Override
    public String toString() {
        return "Carta{" + "palo='" + palo + '\'' + ", cadena='" + cadena + '\'' + '}';
    }
}
