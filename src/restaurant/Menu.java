package restaurant;

import restaurant.elements.*;
import restaurant.interfaces.MenuItem;

import java.util.*;

public class Menu {
    private final List<MenuItem> items;

    public Menu() {
        items = new ArrayList<>();
        items.add(new FoodItem("Burger", 8.5));
        items.add(new FoodItem("Salad", 5.0));
        items.add(new DrinkItem("Coke", 2.5));
        items.add(new DrinkItem("Water", 1.5));
        items.add(new FoodItem("Pizza", 10.0));
    }

    public void showMenu() {
        System.out.println("=== Menu ===");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s - $%.2f%n", i + 1, items.get(i).getName(), items.get(i).getPrice());
        }
    }

    public MenuItem getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        } else {
            return null;
        }
    }

    public int size() {
        return items.size();
    }
}


