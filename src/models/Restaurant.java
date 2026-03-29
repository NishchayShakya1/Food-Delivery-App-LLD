package models;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    // To generate new restaurant id automatically
    private static int nextRestaurantId = 0;

    private int restaurantId;
    private String name;
    private String location;
    private List<MenuItem> menu =  new ArrayList<MenuItem>();

    public Restaurant(String name, String location) {
        this.restaurantId = nextRestaurantId++;
        this.name = name;
        this.location = location;
    }
    public int getRestaurantId() {
        return restaurantId;
    }
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
    public String getName() {
        return name;

    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public List<MenuItem> getMenu() {
        return menu;
    }
    public void setMenu(MenuItem item) {
        menu.add(item);
    }

}
