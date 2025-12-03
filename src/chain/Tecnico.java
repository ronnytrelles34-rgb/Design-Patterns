package chain;

public class Tecnico extends ManejadorReclamo {
    @Override
    public boolean procesarReclamo(SolicitudCambio solicitud) {
        if (verificarFalloCubierto(solicitud)) {
            System.out.println("[Técnico] Fallo cubierto por garantía. Verificando stock...");
            if (siguiente != null) {
                return siguiente.procesarReclamo(solicitud);
            }
        } else {
            System.out.println("[Técnico] RECHAZADO: Daño causado por el usuario.");
        }
        return false;
    }

    // Método privado explícito mostrado en el diagrama
    private boolean verificarFalloCubierto(SolicitudCambio solicitud) {
        return "FABRICA".equals(solicitud.tipoFallo);
    }
}
