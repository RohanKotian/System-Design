// A factory class that decides which concrete class to instantiate

interface Burger{
    void prepare();
}

class BasicBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Burger with bun, patty, and ketchup");
    }
}

class StandardBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Standard Burger with bun, patty, cheese and sauce");
    }
}

class PremiumBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Premium Burger with bun, double patty, cheese, lettuce, and sauce");
    }
}

class BurgerFactory{
    public Burger createBurger(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicBurger();
        }
        else if(type.equalsIgnoreCase("Standard")){
            return new StandardBurger();
        }
        else if(type.equalsIgnoreCase("Premium")){
            return new PremiumBurger();
        }
        else{
            System.out.println("Invalid Burger Type");
            return null;
        }
    }
}

public class SimpleFactory{
    public static void main(String[] args) {
        String type = "Standard";
        
        BurgerFactory myBurgerFactory = new BurgerFactory();
        Burger burger = myBurgerFactory.createBurger(type);
        
        if(burger != null){
            burger.prepare();
        }
    }
}