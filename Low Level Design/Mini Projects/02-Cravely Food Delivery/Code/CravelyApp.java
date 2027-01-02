import java.util.List;

import javax.management.Notification;

import Strategies.PaymentStrategy;
import factories.NowOrderFactory;
import factories.OrderFactory;
import factories.ScheduledOrderFactory;
import managers.OrderManager;
import managers.RestaurantManager;
import models.Cart;
import models.MenuItem;
import models.Order;
import models.Restaurant;
import models.User;
import services.NotificationService;

public class CravelyApp {
    
    public CravelyApp(){
        initializeRestaurants();
    }

    public void initializeRestaurants(){
        Restaurant restaurant1 = new Restaurant("Bademiya", "Mumbai");
        restaurant1.addMenuItem(new MenuItem("P1", "Chicken Bhunna", 3.99));
        restaurant1.addMenuItem(new MenuItem("P2", "Rumali Roti", 1.29));
        
        Restaurant restaurant2 = new Restaurant("Benne Dosa", "Bengaluru");
        restaurant2.addMenuItem(new MenuItem("P1", "Sada Dosa", 1.85));
        restaurant2.addMenuItem(new MenuItem("P2", "Medu Vada", 1.35));
        restaurant2.addMenuItem(new MenuItem("P3", "Filter Coffee", 0.99));
        
        Restaurant restaurant3 = new Restaurant("Candies", "Mumbai");
        restaurant3.addMenuItem(new MenuItem("P1", "French Toast", 2.25));
        restaurant3.addMenuItem(new MenuItem("P2", "Pancakes", 1.99));
        restaurant3.addMenuItem(new MenuItem("P3", "Cold Coffee", 1.65));

        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        restaurantManager.addRestaurant(restaurant1);
        restaurantManager.addRestaurant(restaurant2);
        restaurantManager.addRestaurant(restaurant3);
    }

    public List<Restaurant> searchRestaurants(String location){
        return RestaurantManager.getInstance().searchByLocation(location);
    }

    public void selectRestaurant(User user, Restaurant restaurant){
        Cart cart = user.getCart();
        cart.setRestaurant(restaurant);
    }

    public void addToCart(User user, String itemCode){
        Restaurant restaurant = user.getCart().getRestaurant();
        if(restaurant == null){
            System.out.println("Please select a restaurant first");
            return;
        }
        for(MenuItem item:restaurant.getMenu()){
            if(item.getCode().equals(itemCode)){
                user.getCart().addItem(item);
                break;
            }
        }
    }

    public Order checkoutNow(User user, String orderType, PaymentStrategy paymentStrategy){
        return checkout(user, orderType, paymentStrategy, new NowOrderFactory());
    }

    public Order checkoutScheduled(User user, String orderType, PaymentStrategy paymentStrategy, String schedule){
        return checkout(user, orderType, paymentStrategy, new ScheduledOrderFactory(schedule));
    }

    public Order checkout(User user, String orderType, PaymentStrategy paymentStrategy, OrderFactory orderFactory){
        if(user.getCart().isEmpty()) return null;

        Cart userCart = user.getCart();
        Restaurant orderedRestaurant = userCart.getRestaurant();
        List<MenuItem> itemsOrdered = userCart.getItems();
        double totalCost = userCart.getTotalCost();

        Order order = orderFactory.createOrder(user, userCart, orderedRestaurant, itemsOrdered, paymentStrategy, totalCost, orderType);
        OrderManager.getInstance().addOrder(order);
        return order;
    }

    public void payForOrder(User user, Order order){
        boolean isPaymentSuccess = order.processPayment();

        if(isPaymentSuccess){
            NotificationService.notify(order);
            user.getCart().clear();
        }
    }

    public void printUserCart(User user){
        System.out.println("Items in cart:");
        System.out.println("------------------------------------");
        for (MenuItem item : user.getCart().getItems()) {
            System.out.println(item.getCode() + " : " + item.getName() + " : $" + item.getPrice());
        }
        System.out.println("------------------------------------");
        System.out.println("Grand total : $" + user.getCart().getTotalCost());
    }
}
