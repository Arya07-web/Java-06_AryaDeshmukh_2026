/*-Create a class named Cuboid with three instance variables: length, width, and height, all of type double. 
-Create a method volume() that prints the volume of the cuboid, 
-Create another method displayDimensions() that prints the dimensions of the cuboid.

-In a separate class named CuboidDemo, write the main method. Within this method:
-Instantiate two objects of type Cuboid.
-Assign the following values to cuboid1: length = 10.0, width = 5.0, height = 2.0.
-Assign the following values to cuboid2: length = 6.0, width = 4.0, height = 3.0.
-Call the volume() and displayDimensions() methods on both cuboid1 and cuboid2.
- display the one with the largest volume. */


class Cuboid{
    double length;
    double width;
    double height;

    Cuboid(double l , double w,double h){
        length = l;
        width  = w;
        height = h;
    }

    double volume(){
        double volume;
        volume = length * width * height;
        return volume;
    }

    void displayDimensions(){
        System.out.println("Length : "+length);
        System.out.println("Width : "+width);
        System.out.println("Height : "+height);
    }
}

public class Cuboid_Demo{
    public static void main(String[]args){
        Cuboid c1 = new Cuboid(10.0,5.0,2.0);
        Cuboid c2 = new Cuboid(6.0,4.0,3.0);

        System.out.println("Displaying cuboid 1 dimensions and volume : ");
        c1.displayDimensions();
        double volume1 = c1.volume();
        System.out.println("Volume : "+volume1);

        System.out.println("Displaying cuboid 2 dimensions and volume : ");
        c2.displayDimensions();
        double volume2 = c2.volume();
        System.out.println("Volume : "+volume2);

        if(volume1 > volume2)
            System.out.println("Voume of cuboid 1 is greater than cuboid 2");
        else
            System.out.println("Volume of cuboid 2 is greater than cuboid 1");
    }
}