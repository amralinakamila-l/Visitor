package restaurant;

import restaurant.interfaces.MenuItem;
import restaurant.visitors.PricingVisitor;
import restaurant.visitors.NutritionVisitor;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        List<MenuItem> order = new ArrayList<>();
        List<Integer> quantities = new ArrayList<>();

        System.out.println("Welcome to our restaurant!");

        boolean ordering = true;
        while (ordering) {
            menu.showMenu();
            System.out.print("Enter menu item number to order (0 to finish): ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 0) {
                ordering = false;
            } else if (choice > 0 && choice <= menu.size()) {
                MenuItem selected = menu.getItem(choice - 1);
                System.out.print("Enter quantity: ");
                int qty = Integer.parseInt(scanner.nextLine());

                for (int i = 0; i < qty; i++) {
                    order.add(selected);
                }
                quantities.add(qty);
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        PricingVisitor pricingVisitor = new PricingVisitor();
        NutritionVisitor nutritionVisitor = new NutritionVisitor();

        System.out.println("\nYour order:");
        Map<String, Integer> summary = new LinkedHashMap<>();
        for (MenuItem item : order) {
            item.accept(pricingVisitor);
            item.accept(nutritionVisitor);
            summary.put(item.getName(), summary.getOrDefault(item.getName(), 0) + 1);
        }

        summary.forEach((name, qty) -> System.out.println(name + " x " + qty));

        System.out.printf("Total price: $%.2f%n", pricingVisitor.getTotal());
    }
}


