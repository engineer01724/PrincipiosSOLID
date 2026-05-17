/**
 * EJEMPLO DE VIOLACIÓN DEL DIP (Dependency Inversion Principle)
 *
 * En este código, la clase de alto nivel ('Auto') depende directamente
 * de una clase de bajo nivel ('MotorNafta'). Esto genera un acoplamiento fuerte.
 */

class MotorNafta {
    public void encender() {
        System.out.println("Motor a nafta encendido... Brum, brum!");
    }

    public void acelerar() {
        System.out.println("Inyectando gasolina y acelerando.");
    }
}

class Auto {
    // VIOLACIÓN: El auto está rígidamente atado al motor a nafta.
    // No podemos cambiar el motor sin modificar la clase Auto.
    private MotorNafta motor;

    public Auto() {
        // VIOLACIÓN: El auto se encarga de instanciar su propia dependencia.
        this.motor = new MotorNafta();
    }

    public void conducir() {
        System.out.println("Preparando el auto para conducir...");
        motor.encender();
        motor.acelerar();
    }
}

public class Main {
    public static void main(String[] args) {
        Auto miAuto = new Auto();
        miAuto.conducir();

        // ¿Qué pasa si ahora queremos crear un Auto eléctrico con un 'MotorElectrico'?
        // Tendríamos que modificar la clase 'Auto', cambiar el tipo de atributo,
        // cambiar el constructor, rompiendo también el principio Open/Closed (OCP).
    }
}