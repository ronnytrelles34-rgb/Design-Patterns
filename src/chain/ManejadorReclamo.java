package chain;

public abstract class ManejadorReclamo {
    protected ManejadorReclamo siguiente;

    public ManejadorReclamo setSiguiente(ManejadorReclamo siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    // Nombre actualizado para coincidir con el diagrama de secuencia
    public abstract boolean procesarReclamo(SolicitudCambio solicitud);
}