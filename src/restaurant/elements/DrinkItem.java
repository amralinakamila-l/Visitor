package restaurant.elements;

import restaurant.interfaces.MenuItem;
import restaurant.interfaces.MenuItemVisitor;

public class DrinkItem implements MenuItem {
    private final String name;
    private final double price;

    public DrinkItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getPrice() { return price; }
}
