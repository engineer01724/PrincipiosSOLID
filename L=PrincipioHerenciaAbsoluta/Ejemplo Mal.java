/**
 * EJEMPLO DE VIOLACIÓN DEL LSP
 *
 * El error aquí es asumir que TODAS las aves pueden volar.
 * Al heredar 'Avestruz' de 'Ave', estamos forzando a la subclase a
 * implementar un comportamiento que no posee.
 */

class Ave {
    public void volar() {
        System.out.println("El ave está volando...");
    }

    public void comer() {
        System.out.println("El ave está comiendo...");
    }
}

class Loro extends Ave {
    // El loro vuela perfectamente, no hay problema aquí.
}

class Avestruz extends Ave {
    @Override
    public void volar() {
        // CODE SMELL: Lanzar una excepción porque el método no tiene sentido
        // para esta clase es una violación clara del LSP.
        throw new UnsupportedOperationException("Las avestruces no pueden volar.");
    }
}

public class Main {
    public static void hacerVolar(Ave ave) {
        // Este método espera que CUALQUIER ave pueda volar.
        ave.volar();
    }

    public static void main(String[] args) {
        Ave miLoro = new Loro();
        Ave miAvestruz = new Avestruz();

        hacerVolar(miLoro); // Funciona bien.

        // ¡CRASH! El programa falla porque Avestruz no puede sustituir a Ave
        // en este contexto sin romper la ejecución.
        hacerVolar(miAvestruz);
    }
}