/* The Factory Method is a creational design pattern that provides an interface for creating objects
 in a superclass, while allowing subclasses to alter the type of objects that will be created */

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

class BasicWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Wheat Burger with bun, patty, and ketchup");
    }
}

class StandardWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Standard Wheat Burger with bun, patty, cheese and sauce");
    }
}

class PremiumWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Preparing Premium Wheat Burger with bun, double patty, cheese, lettuce, and sauce");
    }
}

interface BurgerFactory{
    Burger createBurger(String type);
}

class McDonalds implements BurgerFactory{
    @Override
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

class BurgerKing implements BurgerFactory{
    @Override
    public Burger createBurger(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicWheatBurger();
        }
        else if(type.equalsIgnoreCase("Standard")){
            return new StandardWheatBurger();
        }
        else if(type.equalsIgnoreCase("Premium")){
            return new PremiumWheatBurger();
        }
        else{
            System.out.println("Invalid Burger Type");
            return null;
        }
    }
}

public class FactoryMethod{
    public static void main(String[] args) {
        String type = "Standard";
        
        BurgerFactory myBurgerFactory = new BurgerKing();
        Burger burger = myBurgerFactory.createBurger(type);
        
        if(burger != null){
            burger.prepare();
        }
    }
}