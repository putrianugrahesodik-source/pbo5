// Interface
interface Fuel {
    void fuelType();
}

// Abstract class
abstract class AbstractVehicle {
    abstract void start(); // method abstract
    void stop() {          // method non-abstract
        System.out.println("Kendaraan berhenti.");
    }
}

// Subclass Car
class CarAbs extends AbstractVehicle implements Fuel {
    @Override
    void start() {
        System.out.println("Mobil dinyalakan dengan tombol start.");
    }

    @Override
    public void fuelType() {
        System.out.println("Bahan bakar: bensin.");
    }
}

// Subclass Motorcycle
class MotorcycleAbs extends AbstractVehicle implements Fuel {
    void start() {
        System.out.println("Motor dinyalakan dengan kick starter.");
    }

    public void fuelType() {
        System.out.println("Bahan bakar: pertalite.");
    }
}

// Main class
public class MainAbstraction {
    public static void main(String[] args) {
        CarAbs car = new CarAbs();
        MotorcycleAbs motor = new MotorcycleAbs();

        car.start();
        car.fuelType();
        car.stop();

        System.out.println("------------------");

        motor.start();
        motor.fuelType();
        motor.stop();
    }
}