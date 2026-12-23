public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        Driver danial = new Driver("Danial", "KZ101");
        Driver sayat = new Driver("Sayat", "KZ202");

        car.setDriver(danial);
        motorcycle.setDriver(danial);
        truck.setDriver(sayat);

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.getDriver().displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
