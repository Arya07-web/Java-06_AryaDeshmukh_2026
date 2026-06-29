/*- Create a class City with data members: name, population, and area.
	-Define a parameterized constructor to initialize these values.
	-Define a copy constructor to create a new city object by copying another city object.
	-Define a method display() to print city details.

	- In the main method:
	- Create one City object using the parameterized constructor.
	- Create another City object using the copy constructor.

	- Display both objects to verify the copied values. */

class City{
    String name;
    int population;
    float area;

    City(String n , int p , float a){
        name = n;
        population = p;
        area = a;
    }

    City(City c){
        name = c.name;
        population = c.population;
        area = c.area;
    }

    void display(){
        System.out.println("Name of city : "+name);
        System.out.println("Population of the city : "+population);
        System.out.println("Area of the city : "+area);
    }
}

public class City_Test{
    public static void main(String[]args){
        City c1 = new City("Pune",100000,8342.6f);
        System.out.println("Displaying details using parameterized constructor : ");
        c1.display();

        City c2 = new City(c1);
        System.out.println("\nDisplaying details using copy constructor : ");
        c2.display();
    }
}