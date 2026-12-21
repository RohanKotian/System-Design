/* Provides an interface for creating families of related objects without specifying their concrete 
classes */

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

interface GarlicBread{
    void prepare();
}

class BasicGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Garlic Bread with butter and garlic");
    }
}

class CheeseGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Garlic Bread with butter, garlic and cheese");
    }
}

class BasicWheatGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Wheat Garlic Bread with butter and garlic");
    }
}

class CheeseWheatGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Preparing Basic Garlic Bread with butter, garlic and cheese");
    }
}


interface FoodFactory{
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
}

class McDonalds implements FoodFactory{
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

    @Override
    public GarlicBread createGarlicBread(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicGarlicBread();
        }
        else if(type.equalsIgnoreCase("cheese")){
            return new CheeseGarlicBread();
        }
        else{
            System.out.println("Invalid Garlic Bread Type");
            return null;
        }
    }
}

class BurgerKing implements FoodFactory{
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

    @Override
    public GarlicBread createGarlicBread(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicWheatGarlicBread();
        }
        else if(type.equalsIgnoreCase("cheese")){
            return new CheeseWheatGarlicBread();
        }
        else{
            System.out.println("Invalid Garlic Bread Type");
            return null;
        }
    }    
}

public class AbstractFactory {
    public static void main(String[] args) {
        String burgerType = "Premium";
        String garlicBreadType = "basic";

        FoodFactory foodFactory = new BurgerKing();

        Burger burger = foodFactory.createBurger(burgerType);
        GarlicBread garlicBread = foodFactory.createGarlicBread(garlicBreadType);

        if(burger != null) burger.prepare();
        if(garlicBread != null) garlicBread.prepare();
    }    
}
