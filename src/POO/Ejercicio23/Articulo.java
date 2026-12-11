package POO.Ejercicio23;

public class Articulo {
    private int codigo;
    private String descripcion;
    private String precioCompra;
    private String precioVenda;
    private int stock;

    public Articulo(int codigo, String descripcion, String precioCompra, String precioVenda, int stock) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioCompra = precioCompra;
        this.precioVenda = precioVenda;
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(String precioCompra) {
        this.precioCompra = precioCompra;
    }

    public String getPrecioVenda() {
        return precioVenda;
    }

    public void setPrecioVenda(String precioVenda) {
        this.precioVenda = precioVenda;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Articulo{" +
                "codigo=" + codigo +
                ", descripcion='" + descripcion + '\'' +
                ", precioCompra='" + precioCompra + '\'' +
                ", precioVenda='" + precioVenda + '\'' +
                ", stock=" + stock +
                '}';
    }
}
