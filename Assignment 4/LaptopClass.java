/*
	-Create a class Laptop with company name, model, and price. 
	-Overload constructors to initialize:
										- Only company name
										- Company name + model
										- Company name + model + price
*/ 

class Laptop{
    String CompanyName;
    String model;
    int price;

    Laptop(String c){
        CompanyName = c;
        model = "unkown";
        price = 0;
    }

    Laptop(String c , String m){
        CompanyName = c;
        model = m;
        price = 0;
    }

    Laptop(String c , String m , int p){
        CompanyName = c;
        model = m;
        price = p;
    }

    void display(){
        System.out.println("Company name : "+CompanyName);
        System.out.println("Model : "+model);
        System.out.println("Price : "+price);
    }
}

public class LaptopClass{
    public static void main(String[]args){
        Laptop l1 = new Laptop("Dell");
        System.out.println("Laptop details with single paramter constructor : ");
        l1.display();

        Laptop l2 = new Laptop("Dell","Inspiron 15");
        System.out.println("Laptop details with double paramter constructor : ");
        l2.display();

        Laptop l3 = new Laptop("Dell","Inspiron 15" , 55000);
        System.out.println("Laptop details with 3 paramter constructor : ");
        l3.display();
    }
}