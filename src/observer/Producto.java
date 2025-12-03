package observer;

public class Producto {
    private String nombre;
    private int stock;
    private boolean enGarantia;

    public Producto(String nombre, int stock, boolean enGarantia) {
        this.nombre = nombre;
        this.stock = stock;
        this.enGarantia = enGarantia;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
