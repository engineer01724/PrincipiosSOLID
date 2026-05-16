/**
 * EJEMPLO DE VIOLACIÓN DEL OCP (Open/Closed Principle)
 *
 * Este código falla porque cada vez que queremos añadir un nuevo tipo de descuento,
 * tenemos que MODIFICAR la clase 'CalculadorDescuento'.
 */

enum TipoDescuento {
    NORMAL, VIP, BLACK_FRIDAY
}

class CalculadorDescuento {
    public double aplicarDescuento(double importe, TipoDescuento tipo) {
        // CODE SMELL: El uso de switch o if-else anidados para lógica de negocio
        // indica que la clase no es extensible sin ser modificada.
        if (tipo == TipoDescuento.NORMAL) {
            return importe * 0.90; // 10% dto
        } else if (tipo == TipoDescuento.VIP) {
            return importe * 0.80; // 20% dto
        } else if (tipo == TipoDescuento.BLACK_FRIDAY) {
            return importe * 0.50; // 50% dto
        }

        // Si mañana queremos añadir "DESCUENTO_VERANO", tenemos que venir aquí
        // y añadir otro 'else if', rompiendo el principio OCP.

        return importe;
    }
}

public class Main {
    public static void main(String[] args) {
        CalculadorDescuento calculador = new CalculadorDescuento();
        System.out.println("Precio final VIP: " + calculador.aplicarDescuento(100, TipoDescuento.VIP));
    }
}