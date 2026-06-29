/*Inner Class Practice

	- Create a class Car with:
	- An instance variable brand.
	- An inner class Engine with variable horsePower.
	- Write a method showDetails() in Engine that prints car brand + horsepower.
	- In main(), create Car and its Engine, then display details. */

class Car {
    String brand;

    Car(String brand) {
        this.brand = brand;
    }

    class Engine {
        int horsePower;

        Engine(int horsePower) {
            this.horsePower = horsePower;
        }

        void showDetails() {
            System.out.println("Car Brand: " + brand + ", Engine HorsePower: " + horsePower);
        }
    }
}

public class CarDemo {
    public static void main(String[] args) {
        Car car = new Car("Tesla");

        Car.Engine engine = car.new Engine(500);

        engine.showDetails();
    }
}
