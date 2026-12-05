package Bermudito.PooBoletin2;

public class Equipo {
    private PlacaBase placa;
    private Microprocesador micro;
    private DiscoDuro disco;
    private TarjetaGrafica tarjeta;

    public Equipo(PlacaBase placa, Microprocesador micro, DiscoDuro disco, TarjetaGrafica tarjeta) {
        this.placa = placa;
        this.micro = micro;
        this.disco = disco;
        this.tarjeta = tarjeta;
    }

    @Override
    public String toString() {
        if (placa.compatibleMicro(micro)) {
            return "=== CONFIGURACIÓN DEL EQUIPO ===\n" +
                    placa.toString() + "\n" +
                    micro.toString() + "\n" +
                    disco.toString() + "\n" +
                    tarjeta.toString();
        } else {
            return "Error: La placa base y el microprocesador no son compatibles.";
        }
    }
}