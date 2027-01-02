import java.util.List;

import Strategies.UpiPaymentStrategy;
import models.Order;
import models.Restaurant;
import models.User;

public class Main{
    public static void main(String args[]){
        CravelyApp cravely = new CravelyApp();

        // Simulate a user coming in (Happy Flow)
        User user = new User(101, "Rohan", "Mumbai");
        System.out.println("User: " + user.getName() + " is active");

        // User searches for restaurants by location
        List<Restaurant> restaurantList = cravely.searchRestaurants("Bengaluru");

        if(restaurantList.isEmpty()){
            System.out.println("No restaurants found");
            return;
        }

        System.out.println("Found Restaurants: ");
        for(Restaurant restaurant : restaurantList){
            System.out.println(" - " + restaurant.getName());
        }

        // User selects restaurant
        cravely.selectRestaurant(user, restaurantList.get(0));
        System.out.println("Selected restaurant: " + restaurantList.get(0).getName());

        // User adds items to Cart
        cravely.addToCart(user, "P1");
        cravely.addToCart(user, "P2");

        cravely.printUserCart(user);

        // User checksout the cart 
        Order order = cravely.checkoutNow(user, "Delivery", new UpiPaymentStrategy("1234567890"));

        // User pays for the cart. If payment is successfull, notification is sent
        cravely.payForOrder(user, order);
    }
}