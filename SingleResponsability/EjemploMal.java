/**
 * EJEMPLO DE VIOLACIÓN DEL SRP
 *
 * Esta clase 'Factura' tiene demasiadas responsabilidades:
 * 1. Gestionar los datos de la factura.
 * 2. Calcular totales (Lógica de negocio).
 * 3. Persistencia en base de datos (Acceso a datos).
 * 4. Enviar notificaciones (Comunicación).
 */
public class Factura {
    private String id;
    private double importe;

    public Factura(String id, double importe) {
        this.id = id;
        this.importe = importe;
    }

    // Responsabilidad 1: Lógica de negocio
    public double calcularImpuesto() {
        return this.importe * 0.21;
    }

    // Responsabilidad 2: Persistencia
    // Si la base de datos cambia (de SQL a MongoDB), esta clase debe modificarse.
    public void guardarEnBaseDeDatos() {
        System.out.println("Guardando la factura " + id + " en la base de datos MySQL...");
    }

    // Responsabilidad 3: Notificaciones
    // Si queremos cambiar el formato del correo o usar SMS, esta clase debe modificarse.
    public void enviarEmailConfirmacion() {
        System.out.println("Enviando factura por email al cliente...");
    }

    // Getters y Setters
    public String getId() { return id; }
    public double getImporte() { return importe; }
}