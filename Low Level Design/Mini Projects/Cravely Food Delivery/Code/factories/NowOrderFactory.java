package factories;

import java.util.List;
import Strategies.PaymentStrategy;
import Utils.TimeUtils;
import models.*;

public class NowOrderFactory implements OrderFactory{
    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems, 
        PaymentStrategy paymentStrategy, double totalCost, String orderType){
            
            Order order = null;

            if(orderType.equals("Delivery")){
                DeliveryOrder deliveryorder = new DeliveryOrder();
                deliveryorder.setUserAddress(user.getAddress());
                order = deliveryorder;
            }
            else{
                PickupOrder pickupOrder = new PickupOrder();
                pickupOrder.setRestaurantAddress(restaurant.getLocation());
                order = pickupOrder;
            }

            order.setUser(user);
            order.setRestaurant(restaurant);
            order.setItems(menuItems);
            order.setPaymentStrategy(paymentStrategy);
            order.setScheduled(TimeUtils.getCurrentTime());
            order.setTotal(totalCost);
            return order;
    }
}
