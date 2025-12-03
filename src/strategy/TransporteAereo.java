package strategy;

public class TransporteAereo implements EstrategiaTransporte {
    @Override
    public void transportar(String paquete, String destino) {
        System.out.println("--> Distribuyendo '" + paquete + "' por VÍA AÉREA a " + destino + 
                         ". Costo alto, entrega inmediata.");
    }
}