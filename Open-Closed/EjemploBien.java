/**
 * EJEMPLO APLICANDO OCP
 *
 * Utilizamos polimorfismo e interfaces. La clase 'CalculadorDescuento'
 * ahora está CERRADA para modificación pero ABIERTA para extensión.
 */

interface Descuento {
    double aplicar(double importe);
}

class DescuentoNormal implements Descuento {
    public double aplicar(double importe) {
        return importe * 0.90;
    }
}

class DescuentoVIP implements Descuento {
    public double aplicar(double importe) {
        return importe * 0.80;
    }
}

class DescuentoBlackFriday implements Descuento {
    public double aplicar(double importe) {
        return importe * 0.50;
    }
}

// Si queremos añadir un descuento de verano, simplemente creamos una clase nueva:
class DescuentoVerano implements Descuento {
    public double aplicar(double importe) {
        return importe * 0.85;
    }
}

class CalculadorDescuento {
    // Esta clase ya no sabe (ni le importa) cuántos tipos de descuento existen.
    // Está cerrada a cambios: no importa cuántos descuentos nuevos inventemos.
    public double calcularPrecioFinal(double importe, Descuento estrategia) {
        return estrategia.aplicar(importe);
    }
}

public class Main {
    public static void main(String[] args) {
        CalculadorDescuento calculador = new CalculadorDescuento();

        // Podemos pasar cualquier implementación de la interfaz 'Descuento'
        double precioVip = calculador.calcularPrecioFinal(100, new DescuentoVIP());
        double precioVerano = calculador.calcularPrecioFinal(100, new DescuentoVerano());

        System.out.println("Precio final VIP: " + precioVip);
        System.out.println("Precio final Verano: " + precioVerano);
    }
}