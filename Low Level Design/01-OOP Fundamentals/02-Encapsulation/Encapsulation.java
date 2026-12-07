class SportsCar{
    private String brand;
    private String model;
    private boolean isEngineOn = false;
    private int currentGear = 0;
    private int currentSpeed = 0;

    private String tyreBrand;

    public SportsCar(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    public int getSpeed(){
        return currentSpeed;
    }

    public void setTyreBrand(String tyreBrand){
        this.tyreBrand = tyreBrand;
    }

    public String getTyreBrand(){
        return tyreBrand;
    }

    public void startEngine(){
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine turned on");
    }
    
    public void shiftGear(int gear){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot shift gear.");
        }
        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear: " + currentGear);
    }

    public void accelerate(){
        if(!isEngineOn){
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Car accelerated to " + currentSpeed + " kmph");        
    }

    public void brake(){
        currentSpeed -= 20;
        if(currentSpeed < 0) currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed is now: " + currentSpeed + " kmph");   
    }

    public void stopEngine(){
        isEngineOn = false;
        currentGear = 0;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off." );
    }
};

public class Encapsulation{
    public static void main(String args[]){
        SportsCar mySportsCar = new SportsCar("Porsche", "911");

        mySportsCar.startEngine();
        mySportsCar.shiftGear(1);
        mySportsCar.accelerate();
        mySportsCar.shiftGear(2);
        mySportsCar.accelerate();
        mySportsCar.brake();
        mySportsCar.stopEngine();

        System.out.println("Current Speed of My Sports Car is " + mySportsCar.getSpeed());
        mySportsCar.setTyreBrand("MRF");
        System.out.println("Brand of tyre of My Sports Car is " + mySportsCar.getTyreBrand());
    }
}