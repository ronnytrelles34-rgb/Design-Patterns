package chain;

public class JefeInventario extends ManejadorReclamo {
    @Override
    public boolean procesarReclamo(SolicitudCambio solicitud) {
        if (certificarExistenciaBodega()) {
            System.out.println("[Jefe Inventario] Hay stock para reposición.");
            
            if (solicitud.precio > 1000) {
                System.out.println("[Jefe Inventario] Producto costoso (>1000). Requiere aprobación de Gerencia.");
                if (siguiente != null) {
                    return siguiente.procesarReclamo(solicitud);
                }
            } else {
                System.out.println("[Jefe Inventario] APROBADO: Cambio autorizado.");
                return true;
            }
        } else {
             System.out.println("[Jefe Inventario] RECHAZADO: No hay stock.");
        }
        return false;
    }

    // Método privado explícito mostrado en el diagrama
    private boolean certificarExistenciaBodega() {
        return true; // Simulación de stock
    }
}