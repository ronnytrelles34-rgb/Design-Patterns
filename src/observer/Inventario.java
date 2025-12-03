package observer;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<ObservadorInventario> observadores = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();

    public void adjuntar(ObservadorInventario obs) {
        observadores.add(obs);
    }

    public void desadjuntar(ObservadorInventario obs) {
        observadores.remove(obs);
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        notificar(p, "NUEVO PRODUCTO");
    }

    public void modificarStock(String nombreProducto, int nuevoStock) {
        for (Producto p : productos) {
            if (p.getNombre().equals(nombreProducto)) {
                p.setStock(nuevoStock);
                notificar(p, "STOCK ACTUALIZADO");
                break;
            }
        }
    }

    private void notificar(Producto p, String evento) {
        System.out.println("\n--- Notificando evento: " + evento + " ---");
        for (ObservadorInventario obs : observadores) {
            obs.actualizar(p);
        }
    }
}
