package strategy;

public class DepartamentoLogistica {
    private EstrategiaTransporte estrategia;

    // La estrategia se puede inyectar o cambiar en tiempo de ejecución
    public void setEstrategia(EstrategiaTransporte estrategia) {
        this.estrategia = estrategia;
    }

    public void realizarDistribucion(String paquete, String destino) {
        if (estrategia == null) {
            System.out.println("Error: No se ha definido una estrategia de transporte.");
            return;
        }
        estrategia.transportar(paquete, destino);
    }
}