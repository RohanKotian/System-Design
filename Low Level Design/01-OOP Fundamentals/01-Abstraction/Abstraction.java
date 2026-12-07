interface Car{
    void startEngine();
    void shiftGear(int gear);
    void accelerate();
    void brake();
    void stopEngine();
};

class SportsCar implements Car{
    String brand;
    String model;
    boolean isEngineOn = false;
    int currentGear = 0;
    int currentSpeed = 0;

    SportsCar(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void startEngine(){
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine turned on");
    }
    
    @Override 
    public void shiftGear(int gear){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot shift gear.");
        }
        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear: " + currentGear);
    }
    
    @Override 
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    @Override
    public void brake(){
        currentSpeed -= 20;
        if(currentSpeed < 0) currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed is now: " + currentSpeed + " kmph");   
    }

    @Override 
    public void stopEngine(){
        isEngineOn = false;
        currentGear = 0;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off." );
    }
};

public class Abstraction{
    public static void main(String args[]){
        Car myCar = new SportsCar("Porsche", "911");

        myCar.startEngine();
        myCar.shiftGear(1);
        myCar.accelerate();
        myCar.shiftGear(2);
        myCar.accelerate();
        myCar.brake();
        myCar.stopEngine();
    }
}