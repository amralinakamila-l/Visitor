package restaurant.interfaces;

import restaurant.elements.FoodItem;
import restaurant.elements.DrinkItem;

public interface MenuItemVisitor {
    void visit(FoodItem food);
    void visit(DrinkItem drink);
}

