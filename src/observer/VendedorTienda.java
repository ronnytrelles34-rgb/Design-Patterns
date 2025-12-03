package observer;

public class VendedorTienda implements ObservadorInventario {
    @Override
    public void actualizar(Producto producto) {
        actualizarInventarioLocal(producto);
    }

    // Método privado explícito del diagrama
    private void actualizarInventarioLocal(Producto producto) {
        System.out.println("[Tienda] POS actualizado: " + producto.getNombre());
    }
}