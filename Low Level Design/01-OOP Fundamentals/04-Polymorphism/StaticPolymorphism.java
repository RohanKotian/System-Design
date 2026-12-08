// Method Overloading
class ManualCar{
    private String brand;
    private String model;
    private boolean isEngineOn;
    private int currentSpeed;
    private int currentGear;

    public ManualCar(String brand, String model){
        this.brand = brand;
        this.model = model;
        this.isEngineOn = false;
        this.currentSpeed = 0;
        this.currentGear = 0;
    }

    public void startEngine(){
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine turned on");
    }

    public void stopEngine(){
        isEngineOn = false;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off." );
    }

    public void shiftGear(int gear){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot shift gear.");
        }

        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear: " + currentGear);
    }

    // Overloading accelerate - Static Polymorphism
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    public void accelerate(int speed){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += speed;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    public void brake(){
        currentSpeed -= 20;
        if(currentSpeed < 0) currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed is now: " + currentSpeed + " kmph");   
    }
};

public class StaticPolymorphism{
    public static void main(String args[]){
        ManualCar myManualCar = new ManualCar("Mclaren", "P1");

        myManualCar.startEngine();
        myManualCar.shiftGear(1);
        myManualCar.accelerate();
        myManualCar.accelerate(35);
        myManualCar.brake();
        myManualCar.stopEngine();
    }
}