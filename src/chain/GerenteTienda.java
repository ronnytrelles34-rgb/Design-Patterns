package chain;

public class GerenteTienda extends ManejadorReclamo {
    @Override
    public boolean procesarReclamo(SolicitudCambio solicitud) {
        return aprobarCambioCostoso();
    }

    // Método privado explícito mostrado en el diagrama
    private boolean aprobarCambioCostoso() {
        System.out.println("[Gerente] Revisión final de producto costoso... APROBADO.");
        return true;
    }
}
