import java.util.ArrayList;
import java.util.List;

class Product{
    private String name;
    private double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }
}

// 1. ShoppingCart: Only responsible for Cart related business logic.
class ShoppingCart{
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p){
        products.add(p);
    }

    public List<Product> getProducts(){
        return products;
    }

    public double calculateTotal(){
        double total = 0;
        for(Product p:products){
            total += p.getPrice();
        }
        return total;
    }
}

// 2. ShoppingCartPrinter: Only responsible for printing invoices
class ShoppingCartPrinter{
    private final ShoppingCart cart;

    public ShoppingCartPrinter(ShoppingCart cart){
        this.cart = cart;
    }

    public void printInvoice(){
        System.out.println("Shopping Cart Invoice:");
        for(Product p:cart.getProducts()){
            System.out.println(p.getName() + " - Rs." + p.getPrice());
        }
        System.out.println("Total: Rs." + cart.calculateTotal());
    }
}

// Using Abstraction, Inheritance, and Polymorphism(Runtime/Method Overriding) to achiece OCP
interface Persistence{
    void save(ShoppingCart cart);
}

class SQLPersistence implements Persistence{
    @Override
    public void save(ShoppingCart cart){
        System.out.println("Saving shopping cart to SQL DB...");
    }
}

class MongoPersistence implements Persistence{
    @Override
    public void save(ShoppingCart cart){
        System.out.println("Saving shopping cart to Mongo DB...");
    }
}

class FilePersistance implements Persistence{
    @Override
    public void save(ShoppingCart cart){
        System.out.println("Saving shopping cart to File...");
    }
}

public class OCPViolated {
    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
    
        cart.addProduct(new Product("Laptop", 80000));
        cart.addProduct(new Product("Screen", 15000));
    
        ShoppingCartPrinter printer = new ShoppingCartPrinter(cart);
        printer.printInvoice();

        Persistence sqldb = new SQLPersistence();
        Persistence mongo = new MongoPersistence();
        Persistence file = new FilePersistance();

        sqldb.save(cart);
        mongo.save(cart);
        file.save(cart);
    }
}


