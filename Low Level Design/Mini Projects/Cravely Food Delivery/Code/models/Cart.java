package models;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Restaurant restaurant;
    private List<MenuItem> items = new ArrayList<>();

    public Cart(){
        restaurant = null;
    }
    
    public void setRestaurant(Restaurant restaurant){
        this.restaurant = restaurant;
    }

    public Restaurant getRestaurant(){
        return restaurant;
    }

    public void addItem(MenuItem item){
        if(restaurant == null){
            System.err.println("Cart: Set a restaurant before adding items");
            return;
        }
        items.add(item);
    }

    public List<MenuItem> getItems(){
        return items;
    }

    public double getTotalCost(){
        double total = 0;
        for(MenuItem item:items){
            total += item.getPrice();
        }

        return total;
    }

    public boolean isEmpty(){
        return restaurant == null || items.isEmpty();
    }

    public void clear(){
        items.clear();
        restaurant = null;        
    }
}
