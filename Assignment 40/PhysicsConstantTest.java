class PhysicsConstants {
    public static final double SPEED_OF_LIGHT = 3.0e8; 
    public static final double GRAVITATIONAL_CONSTANT = 6.67430e-11; 

    public static double calculateEnergy(double mass) {
        return mass * SPEED_OF_LIGHT * SPEED_OF_LIGHT;
    }

    
    public static void tryToModifyConstant() {
        // SPEED_OF_LIGHT = 2.5e8; .....//error
    }
}

public class PhysicsConstantTest {
    public static void main(String[] args) {
        double mass = 10; 
        double energy = PhysicsConstants.calculateEnergy(mass);
        System.out.println("Energy for mass " + mass + " kg = " + energy + " Joules");

        PhysicsConstants.tryToModifyConstant();
    }
}

