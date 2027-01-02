package managers;

import java.util.ArrayList;
import java.util.List;
import models.Restaurant;

// Singleton Class
public class RestaurantManager {
    private List<Restaurant> restaurants = new ArrayList<>();
    private static RestaurantManager instance = null;

    private RestaurantManager(){}

    // Simple Singleton
    public static RestaurantManager getInstance(){
        if(instance == null){
            instance = new RestaurantManager();
        }
        return instance;
    }

    public void addRestaurant(Restaurant r){
        restaurants.add(r);
    }

    public List<Restaurant> searchByLocation(String location){
        List<Restaurant> result = new ArrayList<>();
        location = location.toLowerCase();

        for(Restaurant r:restaurants){
            String resLocation = r.getLocation().toLowerCase();
            if(location.equals(resLocation)){
                result.add(r);
            }
        }

        return result;
    }
}
