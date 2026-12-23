import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleTest {
    public static void main(String[] args) {
        Car car = new Car("Ford", 2021, 2, "Petrol");
        Motorcycle bike = new Motorcycle("Honda", 2023, true);
        Truck truck = new Truck("MAN", 2018, 10.0, 2);
        assert car.getDriver() != null && car.getDriver() != bike.getDriver();

        Driver driver = new Driver("Alex", "123");
        car.setDriver(driver);
        bike.setDriver(driver);
        assert car.getDriver() == bike.getDriver();
        try {
            car.setDriver(null);
            throw new AssertionError("Null driver accepted");
        } catch (IllegalArgumentException expected) {
            assert car.getDriver() == driver;
        }

        check(car, "Ford", 2021, "Doors: 2", "car engine starts", "car engine stops");
        check(bike, "Honda", 2023, "Sidecar: yes", "roars to life", "falls silent");
        check(truck, "MAN", 2018, "10.0 tons", "rumbles to life", "shuts down");
        Main.main(args);
        System.out.println("Tests passed.");
    }

    private static void check(Vehicle vehicle, String brand, int year,
                              String detail, String start, String stop) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer));
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        } finally {
            System.setOut(original);
        }
        String output = buffer.toString();
        assert output.contains("Brand: " + brand + ", year: " + year);
        assert output.contains(detail);
        assert output.contains(start) && output.contains(stop);
    }
}
