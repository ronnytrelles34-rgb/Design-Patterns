import observer.*;
import strategy.*;
import chain.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("1. PRUEBA PATRÓN OBSERVER (INVENTARIO)");
        System.out.println("=========================================");
        Inventario inventario = new Inventario();
        CompradorWeb webUser = new CompradorWeb();
        VendedorTienda vendedor = new VendedorTienda();

        // Adjuntar observadores al sujeto
        inventario.adjuntar(webUser);
        inventario.adjuntar(vendedor);

        // Agregamos un producto y luego modificamos stock
        inventario.agregarProducto(new Producto("Laptop Gamer", 10, true));
        inventario.modificarStock("Laptop Gamer", 5);

        System.out.println("\n=========================================");
        System.out.println("2. PRUEBA PATRÓN STRATEGY (LOGÍSTICA)");
        System.out.println("=========================================");
        DepartamentoLogistica logistica = new DepartamentoLogistica();
        
        // Estrategia Automotriz
        logistica.setEstrategia(new TransporteAutomotriz());
        logistica.realizarDistribucion("Televisor 4K", "Quito");

        // Cambio dinámico a Estrategia Aérea
        logistica.setEstrategia(new TransporteAereo());
        logistica.realizarDistribucion("Chip Procesador", "Guayaquil");

        System.out.println("\n=========================================");
        System.out.println("3. PRUEBA CHAIN OF RESPONSIBILITY (GARANTÍA)");
        System.out.println("=========================================");
        
        // Configuración de la cadena: Asistente -> Técnico -> JefeInv -> Gerente
        ManejadorReclamo asistente = new AsistenteAtencion();
        ManejadorReclamo tecnico = new Tecnico();
        ManejadorReclamo jefeInv = new JefeInventario();
        ManejadorReclamo gerente = new GerenteTienda();

        // Construir la cadena de responsabilidad
        asistente.setSiguiente(tecnico)
                 .setSiguiente(jefeInv)
                 .setSiguiente(gerente);

        // Caso 1: Producto barato, dentro de garantía (Aprueba JefeInventario)
        System.out.println("--- Caso 1: Mouse ($20) ---");
        SolicitudCambio sol1 = new SolicitudCambio("Mouse", 20.0, 5, "FABRICA");
        asistente.procesarReclamo(sol1);

        // Caso 2: Producto caro, dentro de garantía (Aprueba GerenteTienda)
        System.out.println("\n--- Caso 2: Mac ($2500) ---");
        SolicitudCambio sol2 = new SolicitudCambio("Mac", 2500.0, 10, "FABRICA");
        asistente.procesarReclamo(sol2);

        // Caso 3: Garantía expirada (Rechaza GerenteTienda)
        System.out.println("\n--- Caso 3: Teclado viejo ---");
        SolicitudCambio sol3 = new SolicitudCambio("Teclado", 50.0, 45, "FABRICA");
        asistente.procesarReclamo(sol3);
    }
}