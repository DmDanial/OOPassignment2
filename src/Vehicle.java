public abstract class Vehicle {
    protected final String brand;
    private final int year;

    private Driver driver;

    protected Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        // Each vehicle starts with its own unassigned driver record.
        this.driver = new Driver("Unassigned", "-");
    }

    public void setDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        this.driver = driver;
    }

    Driver getDriver() {
        return driver;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }
}
