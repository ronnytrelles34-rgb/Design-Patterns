package observer;

public class CompradorWeb implements ObservadorInventario {
    @Override
    public void actualizar(Producto producto) {
        mostrarEnCatalogo(producto);
    }

    // Método privado explícito del diagrama
    private void mostrarEnCatalogo(Producto producto) {
        if (producto.getStock() > 0) {
            System.out.println("[Web] Catálogo actualizado: " + producto.getNombre() + " disponible.");
        }
    }
}