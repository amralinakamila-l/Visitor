package restaurant.visitors;

import restaurant.elements.FoodItem;
import restaurant.elements.DrinkItem;
import restaurant.interfaces.MenuItemVisitor;

public class NutritionVisitor implements MenuItemVisitor {
    @Override
    public void visit(FoodItem food) {
        System.out.println(food.getName() + ": dynamic nutrition info.");
    }

    @Override
    public void visit(DrinkItem drink) {
        System.out.println(drink.getName() + ": dynamic nutrition info.");
    }
}
