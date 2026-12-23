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


    private List<Product> findByName(String lowerQuery) {
        List<Product> result = new ArrayList<>();
        for (Product p : items) {
            if (p.getName().toLowerCase().contains(lowerQuery)) {
                result.add(p);
            }
        }
        return result;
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
            if (!result.isEmpty()) {
                return result;
            } else {
                return findByName(lowerCaseQuery);
            }
        } catch (NumberFormatException e) {
            return findByName(lowerCaseQuery);
        }
    }

    public boolean removeProduct(int id) {
        for (Product p : items) {
            if (p.getId() == id) {
                int index = items.indexOf(p);
                items.remove(index);
                return true;
            }
        }
        return false;
    }
    public List<Product> filterByType(String type) {
        List<Product> result = new ArrayList<>();
        for (Product p : items) {
            if (p.getType().equalsIgnoreCase(type)) {
                result.add(p);
            }
        }
        return result;
    }
}





