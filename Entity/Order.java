package Entity;

import java.util.ArrayList;

public class Order {
    private ArrayList<Product> items = new ArrayList<>();

    public void addItem(Product p) {
        items.add(p);
    }

    public ArrayList<Product> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }
}
