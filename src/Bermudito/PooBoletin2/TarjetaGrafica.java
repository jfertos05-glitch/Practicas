package Bermudito.PooBoletin2;

public class TarjetaGrafica{
    private String marca;
    private String modelo;
    private int numNucleo;
    private float velocidad;
    private int capacidadMemoria;

    public TarjetaGrafica(String marca, String modelo, int numNucleo, float velocidad, int capacidadMemoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.numNucleo = numNucleo;
        this.velocidad = velocidad;
        this.capacidadMemoria = capacidadMemoria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumNucleo() {
        return numNucleo;
    }

    public void setNumNucleo(int numNucleo) {
        this.numNucleo = numNucleo;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    public int getCapacidadMemoria() {
        return capacidadMemoria;
    }

    public void setCapacidadMemoria(int capacidadMemoria) {
        this.capacidadMemoria = capacidadMemoria;
    }

    @Override
    public String toString() {
        return "TarjetaGrafica: \n" +
                "Marca = " + marca + "\n" +
                "Modelo = " + modelo + "\n" +
                "NumNucleo = " + numNucleo + "\n" +
                "Velocidad = " + velocidad + "\n" +
                "CapacidadMemoria = " + capacidadMemoria + "\n";
    }
}
