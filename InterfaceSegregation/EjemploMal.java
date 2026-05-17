/**
 * EJEMPLO DE VIOLACIÓN DEL ISP (Interface Segregation Principle)
 *
 * El error aquí es diseñar una única interfaz "gorda" que asume que todos
 * los dispositivos de oficina pueden realizar todas las funciones.
 */

interface SuperImpresora {
    void imprimir();
    void escanear();
    void enviarFax();
}

class ImpresoraGamaAlta implements SuperImpresora {
    @Override
    public void imprimir() {
        System.out.println("Imprimiendo en alta resolución...");
    }

    @Override
    public void escanear() {
        System.out.println("Escaneando documento a PDF...");
    }

    @Override
    public void enviarFax() {
        System.out.println("Enviando fax...");
    }
}

class ImpresoraEconomica implements SuperImpresora {
    @Override
    public void imprimir() {
        System.out.println("Imprimiendo en blanco y negro...");
    }

    @Override
    public void escanear() {
        // CODE SMELL: Este dispositivo no tiene escáner.
        // Forzamos a la clase a lanzar una excepción o dejar el método vacío.
        throw new UnsupportedOperationException("Este modelo económico no tiene escáner.");
    }

    @Override
    public void enviarFax() {
        // CODE SMELL: Tampoco tiene fax.
        throw new UnsupportedOperationException("Este modelo económico no soporta fax.");
    }
}

public class Main {
    public static void main(String[] args) {
        SuperImpresora basica = new ImpresoraEconomica();

        basica.imprimir(); // Funciona bien.

        try {
            // El cliente confía en la interfaz 'SuperImpresora' y asume que puede escanear,
            // pero el programa fallará estrepitosamente en tiempo de ejecución.
            basica.escanear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}