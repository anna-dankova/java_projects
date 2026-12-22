package TechShopPet;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> items = new ArrayList<>();

    public void addProduct(Product p) {
        if (p == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        items.add(p);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public List<Product> getProducts() {

        return new ArrayList<>(this.items);
    }


    public void clearCart() {
        this.items.clear();
    }

    public List<Product> searchProducts(String query) {
        List<Product> result = new ArrayList<>();
        String lowerCaseQuery = query.toLowerCase();
        try {
            int id = Integer.parseInt(lowerCaseQuery);
            for (Product p : items) {
                if (p.getId() == id) {
                    result.add(p);
                }
            }

        } catch (NumberFormatException e) {
            for (Product p : items) {
                if (p.getName().toLowerCase().contains(lowerCaseQuery)) {
                    result.add(p);
                }
            }
        }
        return result;
    }
}




