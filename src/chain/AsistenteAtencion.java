package chain;

public class AsistenteAtencion extends ManejadorReclamo {
    @Override
    public boolean procesarReclamo(SolicitudCambio solicitud) {
        // Coincide con el mensaje interno del diagrama de secuencia
        if (verificarPeriodoGarantia(solicitud)) {
            System.out.println("[Asistente] Garantía vigente. Pasando a técnico...");
            if (siguiente != null) {
                return siguiente.procesarReclamo(solicitud);
            }
        } else {
            System.out.println("[Asistente] RECHAZADO: El periodo de garantía ha expirado.");
        }
        return false;
    }

    // Método privado explícito mostrado en el diagrama
    private boolean verificarPeriodoGarantia(SolicitudCambio solicitud) {
        return solicitud.diasDesdeCompra <= 30;
    }
}

