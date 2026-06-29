/*- Create a class named Sphere with one instance variable: radius, of type double. 
- Create a method volume() that prints the volume of the sphere, 
- Create another method displayRadius() that prints the radius of the sphere.

-In a separate class named SphereDemo, write the main method. Within this method:
-Instantiate two objects of type Sphere.
-Assign the following value to sphere1: radius = 4.0.
-Assign the following value to sphere2: radius = 2.5.
-Call the volume() and displayRadius() methods on both sphere1 and sphere2.
- display the one with the largest volume. */

class Sphere {
    double radius;

    
    double volume() {
        double v = (4.0 / 3.0) * 3.14 * radius * radius * radius;
        System.out.println("Volume = " + v);
        return v;
    }

    
    void displayRadius() {
        System.out.println("Radius = " + radius);
    }
}

class SphereDemo {
    public static void main(String args[]) {

        
        Sphere sphere1 = new Sphere();
        sphere1.radius = 4.0;

        
        Sphere sphere2 = new Sphere();
        sphere2.radius = 2.5;

        System.out.println("Sphere 1:");
        sphere1.displayRadius();
        double v1 = sphere1.volume();

        System.out.println("\nSphere 2:");
        sphere2.displayRadius();
        double v2 = sphere2.volume();

        
        if (v1 > v2)
            System.out.println("\nSphere 1 has the largest volume.");
        else
            System.out.println("\nSphere 2 has the largest volume.");
    }
}