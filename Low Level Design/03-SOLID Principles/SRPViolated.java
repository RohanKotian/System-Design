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

// Violating SRP: ShoppingCart is handling multiple responsibilities
class ShoppingCart{
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p){
        products.add(p);
    }

    public List<Product> getProducts(){
        return products;
    }

    // 1. Calculates total price in cart.
    public double calculateTotal(){
        double total = 0;
        for(Product p:products){
            total += p.getPrice();
        }
        return total;
    }

    // 2. Violating SRP - Prints invoice (Should be in a separate class)    
    public void printInvoice(){
        System.out.println("Shopping Cart Invoice:");
        for(Product p:products){
            System.out.println(p.getName() + " - Rs." + p.getPrice());
        }
        System.out.println("Total: Rs." + calculateTotal());
    }

    // 3. Violating SRP - Saves to DB (Should be in a separate class)
    public void saveToDatabase(){
        System.out.println("Saving shopping cart to database...");
    }
}

public class SRPViolated {
    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
    
        cart.addProduct(new Product("Laptop", 80000));
        cart.addProduct(new Product("Screen", 15000));
    
        cart.printInvoice();
        cart.saveToDatabase();
    }
}
