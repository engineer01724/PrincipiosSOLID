/**
 * EJEMPLO APLICANDO DIP
 *
 * Introducimos una abstracción ('Motor'). Ahora, la clase de alto nivel 'Auto'
 * y los motores de bajo nivel dependen de esta interfaz común.
 */

interface Motor {
    void encender();
    void acelerar();
}

class MotorNafta implements Motor {
    @Override
    public void encender() {
        System.out.println("Motor a nafta encendido... Brum, brum!");
    }

    @Override
    public void acelerar() {
        System.out.println("Inyectando gasolina y acelerando.");
    }
}

class MotorElectrico implements Motor {
    @Override
    public void encender() {
        System.out.println("Motor eléctrico encendido... Silencio total.");
    }

    @Override
    public void acelerar() {
        System.out.println("Enviando corriente eléctrica. Torque instantáneo.");
    }
}

class Auto {
    // El auto ahora depende únicamente de la ABSTRACCIÓN 'Motor'.
    private final Motor motor;

    // Aplicamos Inyección de Dependencias a través del constructor.
    // El auto no sabe ni le importa qué tipo de motor es, solo que sabe encender y acelerar.
    public Auto(Motor motor) {
        this.motor = motor;
    }

    public void conducir() {
        System.out.println("Preparando el auto para conducir...");
        motor.encender();
        motor.acelerar();
    }
}

public class Main {
    public static void main(String[] args) {
        // 1. Creamos un auto con motor a nafta
        System.out.println("--- Creando Auto a Nafta ---");
        Motor motorNafta = new MotorNafta();
        Auto autoNafta = new Auto(motorNafta);
        autoNafta.conducir();

        // 2. Creamos un auto con motor eléctrico SIN modificar la clase Auto
        System.out.println("\n--- Creando Auto Eléctrico ---");
        Motor motorElectrico = new MotorElectrico();
        Auto autoElectrico = new Auto(motorElectrico);
        autoElectrico.conducir();
    }
}