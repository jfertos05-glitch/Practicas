package Bermudito.PooBoletin2;

public class DiscoDuro{
    private String marca;
    private String tipo;
    private int capacidad;

    public DiscoDuro(String marca, String tipo, int capacidad) {
        this.marca = marca;
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "DiscoDuro: \n" +
                "Marca = " + marca + "\n" +
                "Tipo = " + tipo + "\n" +
                "Capacidad = " + capacidad + "\n";
    }
}
