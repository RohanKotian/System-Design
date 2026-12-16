// A Postcondition must be satisfied after a method is executed.
// Subclasses can strengthen the Postcondition but cannot weaken it.
class Car{
    protected int speed;

    public Car(){
        speed = 0;
    }

    public void accelerate(){
        speed += 20;
        System.out.println("Accelerating. Current Speed is: " + speed);
    }

    // PostCondition: Speed must reduce after brake
    public void brake(){
        speed -= 20;
        System.out.println("Applying brakes. Current Speed is: " + speed);
    }
}

// Subclass can strengthen postcondition - Does not violate LSP
class HybridCar extends Car{
    private int charge;

    public HybridCar(){
        super();
        charge = 50;
    }

    // PostCondition: Speed must reduce after brake
    // PostCondition: Charge must increase.
    @Override
    public void brake(){
        speed -= 10;
        charge += 10;
        System.out.println("Applying brakes. Current Speed is: " + speed);
    }
}

public class PostConditions {
    public static void main(String[] args) {
        Car car = new HybridCar();
        car.accelerate();
        car.brake();
    }
}
