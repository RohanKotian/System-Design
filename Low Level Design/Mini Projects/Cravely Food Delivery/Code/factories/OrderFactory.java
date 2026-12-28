package factories;

import java.util.List;
import Strategies.PaymentStrategy;
import models.*;

// We pass Cart, Restaurant, menuItems seperately even though they are present as fields within 
// USER to prevent tight coupling as well as breaking the principle of least knowledge as the 
// orderFactory and its concrete classes would have to know the fields present in user.

// Uses Factory Design Pattern
public interface OrderFactory {
    Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems, 
        PaymentStrategy paymentStrategy, double totalCost, String orderType);
}
