package strategy;

public class TransporteAutomotriz implements EstrategiaTransporte {
    @Override
    public void transportar(String paquete, String destino) {
        System.out.println("--> Distribuyendo '" + paquete + "' por VÍA AUTOMOTRIZ a " + destino + 
                         ". Costo bajo, tiempo medio.");
    }
}
