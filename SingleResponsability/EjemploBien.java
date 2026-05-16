/**
 * EJEMPLO APLICANDO SRP
 * 
 * Hemos dividido las responsabilidades en clases independientes.
 * Ahora, cada clase tiene una sola razón para cambiar.
 */

// 1. Clase de Dominio: Solo se encarga de los datos de la factura.
class Factura {
    private String id;
    private double importe;

    public Factura(String id, double importe) {
        this.id = id;
        this.importe = importe;
    }

    public String getId() { return id; }
    public double getImporte() { return importe; }
}

// 2. Clase de Lógica: Solo se encarga de los cálculos financieros.
class CalculadoraImpuestos {
    public double calcularIVA(Factura factura) {
        return factura.getImporte() * 0.21;
    }
}

// 3. Clase de Persistencia: Solo se encarga de cómo y dónde se guarda la información.
class FacturaRepository {
    public void guardar(Factura factura) {
        System.out.println("Guardando factura " + factura.getId() + " en la base de datos.");
    }
}

// 4. Clase de Notificación: Solo se encarga de la comunicación con el cliente.
class NotificadorFactura {
    public void enviarPorEmail(Factura factura) {
        System.out.println("Enviando factura " + factura.getId() + " por correo electrónico.");
    }
}

// Ejemplo de uso coordinado
public class Main {
    public static void main(String[] args) {
        Factura miFactura = new Factura("FAC-101", 1000.0);
        
        // Cada objeto hace su trabajo específico
        CalculadoraImpuestos calc = new CalculadoraImpuestos();
        FacturaRepository repo = new FacturaRepository();
        NotificadorFactura notifier = new NotificadorFactura();

        repo.guardar(miFactura);
        notifier.enviarPorEmail(miFactura);
    }
}
