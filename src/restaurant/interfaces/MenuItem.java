package restaurant.interfaces;

public interface MenuItem {
    void accept(MenuItemVisitor visitor);
    String getName();
    double getPrice();
}

