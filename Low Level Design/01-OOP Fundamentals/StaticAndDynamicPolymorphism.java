// Method Overriding and Method Overloading

abstract class Car{
    protected String brand;
    protected String model;
    protected boolean isEngineOn;
    protected int currentSpeed;

    public Car(String brand, String model){
        this.brand = brand;
        this.model = model;
        isEngineOn = false;
        currentSpeed = 0;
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

    public abstract void accelerate();
    public abstract void accelerate(int speed);
    public abstract void brake();
};

class ManualCar extends Car{
    private int currentGear;

    public ManualCar(String brand, String model){
        super(brand, model);
        this.currentGear = 0;
    }

    public void shiftGear(int gear){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot shift gear.");
        }

        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear: " + currentGear);
    }

    // Overriding Parent accelerate Method
    @Override 
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    // Overloading above accelerate Method and Overriding Parent accelerate Method
    @Override
    public void accelerate(int speed){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += speed;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    @Override 
    public void brake(){
        currentSpeed -= 20;
        if(currentSpeed < 0){
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Braking! Speed is now: " + currentSpeed + " kmph");   
    }
};

class ElectricCar extends Car{
    private int batteryLevel;

        public ElectricCar(String brand, String model){
        super(brand, model);
        this.batteryLevel = 0;
    }

    public void chargeBattery(){
        batteryLevel = 100;
        System.out.println(brand + " " + model + " : Battery fully charged. Battery Level: " + batteryLevel);
    }

    @Override 
    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        if(batteryLevel <= 0){
            System.out.println(brand + " " + model + " : Battery dead! Cannot accelerate.");
        }
        batteryLevel -= 10;
        currentSpeed += 15;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph. Battery at " + batteryLevel + "%");
    }
    
    @Override 
    public void accelerate(int speed){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        if(batteryLevel <= 0){
            System.out.println(brand + " " + model + " : Battery dead! Cannot accelerate.");
        }
        batteryLevel -= 15;
        currentSpeed += speed;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph. Battery at " + batteryLevel + "%");
    }

    @Override 
    public void brake(){
        currentSpeed -= 15;
        if(currentSpeed < 0){
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Braking! Speed is now: " + currentSpeed + " kmph. Battery at " + batteryLevel + "%");
    }
}
public class StaticAndDynamicPolymorphism {
    public static void main(String args[]){       
        ManualCar myManualCar = new ManualCar("Mclaren", "P1");

        myManualCar.startEngine();
        myManualCar.shiftGear(1);
        myManualCar.accelerate();
        myManualCar.accelerate(35);
        myManualCar.brake();
        myManualCar.stopEngine();

        System.out.println("-----------------------------");

        ElectricCar myElectricCar = new ElectricCar("Tesla", "Roadster");

        myElectricCar.chargeBattery();
        myElectricCar.startEngine();
        myElectricCar.accelerate();
        myElectricCar.accelerate(25);
        myElectricCar.brake();
        myElectricCar.stopEngine();
    };
}
