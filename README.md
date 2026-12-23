# Vehicle Management System

## Project overview

This Java program manages a car, a motorcycle and a truck. In Main, I put all three objects in one `Vehicle[]` array. For each vehicle, the loop starts the engine, prints the vehicle and driver information, and stops the engine.

## Class hierarchy

![Vehicle class diagram](docs/uml-diagram.png)

`Vehicle` is an abstract class. It stores the brand, year and driver. Its constructor sets the brand and year, and its `displayInfo()` method prints them. The abstract methods `startEngine()` and `stopEngine()` let each subclass define its own engine behavior.

Each subclass calls `super(brand, year)` in its constructor and overrides both engine methods. It also calls `super.displayInfo()` before printing its own details.

| Subclass | Additional information |
| --- | --- |
| Car | Number of doors and fuel type |
| Motorcycle | Whether it has a sidecar |
| Truck | Capacity in tons and number of axles |

The subclasses use the `protected` field `brand` in their engine messages. The other fields are `private`. The methods for starting, stopping and displaying vehicles are `public`. The getter `getDriver()` has default access, so Main can call it from the same package.

## Drivers

Each vehicle creates its own initial `Driver` record marked Unassigned. This is the composition example. When Main calls `setDriver()`, it replaces that record with a driver created separately. This demonstrates aggregation because the Toyota and Yamaha share the same Driver object for Danial. Sayat drives the Volvo. Passing `null` to `setDriver()` throws an exception and keeps the previous driver.

## How to run

Open the project in IntelliJ IDEA, select a JDK and run `Main.java` from the `src` folder. You can also run these commands from the project root.

~~~sh
cd src
javac *.java
java Main
~~~

## Program output

![Console output for the Toyota, Yamaha and Volvo](docs/screenshots/img.png)

The Toyota and Yamaha both show license KZ101. The Volvo shows KZ202. Each vehicle prints its own engine messages and details.

## Optional tests

To run the checks in `tests/VehicleTest.java`, open a terminal in the project root. The `-ea` flag enables Java assertions.

~~~sh
javac -d . src/*.java tests/VehicleTest.java
java -ea VehicleTest
~~~

## Reflection

Inheritance helped me avoid repeating the brand and year in three classes. I could also use the same loop for every vehicle. For example, calling `displayInfo()` on the motorcycle prints whether it has a sidecar, while the truck prints its capacity and number of axles.

The tricky part was understanding the difference between protected and default access. Both work inside the same package. If I moved Car to another package, it could still use the inherited protected field `brand`, but it would lose access to the package-private method `getDriver()`.
