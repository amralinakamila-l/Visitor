package restaurant.visitors;

import restaurant.elements.FoodItem;
import restaurant.elements.DrinkItem;
import restaurant.interfaces.MenuItemVisitor;

public class PricingVisitor implements MenuItemVisitor {
    private double total = 0;

    @Override
    public void visit(FoodItem food) {
        total += food.getPrice();
    }

    @Override
    public void visit(DrinkItem drink) {
        total += drink.getPrice();
    }

    public double getTotal() {
        return total;
    }
}


