package chain;

public class SolicitudCambio {
    public String producto;
    public double precio;
    public int diasDesdeCompra;
    public String tipoFallo; // "FABRICA" o "USUARIO"

    public SolicitudCambio(String producto, double precio, int dias, String fallo) {
        this.producto = producto;
        this.precio = precio;
        this.diasDesdeCompra = dias;
        this.tipoFallo = fallo;
    }
}