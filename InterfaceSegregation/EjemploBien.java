/**
 * EJEMPLO APLICANDO ISP
 *
 * Dividimos la interfaz pesada en interfaces pequeñas y orientadas a roles únicos.
 * Ahora los clientes solo dependen de los métodos que realmente utilizan.
 */

interface Impresora {
    void imprimir();
}

interface Escaner {
    void escanear();
}

interface Fax {
    void enviarFax();
}

class ImpresoraBasica implements Impresora {
    @Override
    public void imprimir() {
        System.out.println("Imprimiendo en blanco y negro de manera sencilla.");
    }
}

class ImpresoraMultifuncion completa implements Impresora, Escaner, Fax {
    @Override
    public void imprimir() {
        System.out.println("Imprimiendo a color...");
    }

    @Override
    public void escanear() {
        System.out.println("Escaneando con alimentador automático...");
    }

    @Override
    public void enviarFax() {
        System.out.println("Enviando fax digital...");
    }
}

public class Main {
    // Este método solo exige la habilidad de imprimir.
    // Cualquier Impresora (básica o multifunción) es bienvenida aquí de forma segura.
    public static void realizarTareaDeImpresion(Impresora dispositivo) {
        dispositivo.imprimir();
    }

    // Este método solo acepta dispositivos que de verdad sepan escanear.
    public static void digitalizarDocumento(Escaner dispositivo) {
        dispositivo.escanear();
    }

    public static void main(String[] args) {
        ImpresoraBasica miImpresoraComun = new ImpresoraBasica();
        ImpresoraMultifuncion miSuperImpresora = new ImpresoraMultifuncion();

        System.out.println("--- Probando Impresora Básica ---");
        realizarTareaDeImpresion(miImpresoraComun);
        // digitalizarDocumento(miImpresoraComun); // El compilador evita que hagamos esto. ¡Seguridad total!

        System.out.println("\n--- Probando Multifunción ---");
        realizarTareaDeImpresion(miSuperImpresora);
        digitalizarDocumento(miSuperImpresora);
    }
}