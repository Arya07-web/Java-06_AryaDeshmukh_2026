/*Create a class Car with model, mileage, price. 
- Accept details for 4 cars and display the model 
  of the cheapest one with mileage above 20.		
 */

import java.util.Scanner;

class Car {
    String model;
    float mileage;
    float price;

    Car(String m, float mil, float p) {
        model = m;
        mileage = mil;
        price = p;
    }
}

public class CarTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Car[] cars = new Car[4];

        // Input 4 cars
        for (int i = 0; i < 4; i++) {
            System.out.println("Enter details for car " + (i + 1));

            System.out.print("Model: ");
            String model = sc.next();

            System.out.print("Mileage: ");
            float mileage = sc.nextFloat();

            System.out.print("Price: ");
            float price = sc.nextFloat();

            cars[i] = new Car(model, mileage, price);
        }

        float minPrice = Float.MAX_VALUE;
        String cheapestModel = "";

        
        for (int i = 0; i < 4; i++) {
            if (cars[i].mileage > 20) {
                if (cars[i].price < minPrice) {
                    minPrice = cars[i].price;
                    cheapestModel = cars[i].model;
                }
            }
        }

        if (cheapestModel.equals("")) {
            System.out.println("No car has mileage above 20");
        } else {
            System.out.println("Cheapest car with mileage > 20: " + cheapestModel);
        }

        sc.close();
    }
}