package TechShopPet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String filePath = "jsonInventory.json";

        InventoryJsonStorage storage = new InventoryJsonStorage();
        StoreInventory inventory = null;
        Cart cart = new Cart();

        try {
            inventory = storage.loadJson(filePath);
        } catch (Exception e) {
            System.out.println("Cant load filePath " + e.getMessage());
            return;
        }
        Scanner myObj = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("""
                    ============================
                             -- MENU: --
                    ============================
                     1. Add new phone
                     2. Add new laptop
                     3. Add new headphones
                     4. Catalog
                     5. Find product
                     6. Delete product
                     7. Save Catalog
                    ----------------------------
                              -- CART:--
                    ----------------------------
                     8. Show cart
                     9. Add product
                     10. Search product
                     11. Delete product
                     12. Filter by type
                     13.
                    ----------------------------
                     0. Exit
                    ============================\s""");

            int choice = readInt(myObj, "Choose an option", 0, 14);
            switch (choice) {
                case 1: {
                    boolean isAdded = addPhoneFromConsole(inventory, myObj);
                    showAddResult(isAdded);
                    break;
                }
                case 2: {
                    boolean isAdded = addLaptopFromConsole(inventory, myObj);
                    showAddResult(isAdded);
                    break;
                }
                case 3: {
                    boolean isAdded = addHeadphonesFromConsole(inventory, myObj);
                    showAddResult(isAdded);
                    break;
                }
                case 4: {
                    List<Product> products = inventory.getAllProducts();

                    if (products.isEmpty()) {
                        System.out.println("Catalog is empty");
                    } else {
                        for (Product p : products) {
                            System.out.println(p);
                        }
                    }
                    break;
                }
                case 5: {
                    searchProductFromConsole(myObj, inventory);
                    break;
                }
                case 6: {
                    removeProductFromConsole(myObj, inventory);
                    break;
                }

                case 7: {
                    try {
                        storage.saveJson(inventory, filePath);
                        System.out.println("Save successful");
                    } catch (IOException e) {
                        System.out.println("Save failed");
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 8: {
                    showCart(cart);
                    break;
                }
                case 9: {
                    addToCartFromConsole(myObj, inventory, cart);
                    break;
                }
                case 10: {
                    searchCartFromConsole(myObj, cart);
                    break;
                }
                case 11: {
                    removeCartFromConsole(myObj, cart);
                    break;
                }
                case 12: {
                    filterCartByTypeFromConsole(myObj, cart);
                    break;
                }
                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Wrong number. Enter number between 0 and 11.");
                    break;
            }

        }

    }

    public static void showAddResult(boolean isAdded) {
        if (isAdded) {
            System.out.println("Success : Product was added");
        } else {
            System.out.println("Error : This ID is already used");
        }
    }

    public static boolean addPhoneFromConsole(StoreInventory inventory, Scanner myObj) {
        String productName = readString(myObj, "Enter Name for phone: ");

        double productPrice = readDouble(myObj, "Enter Price (1-10000): ", 1, 10000);

        int productId = readInt(myObj, "Enter Id (100-1000): ", 100, 1000);

        int cameraCount = readInt(myObj, "Enter count of cameras(1-10) : ", 1, 10);

        return inventory.addProduct(new Phone(productName, productPrice, productId, cameraCount));
    }

    public static boolean addLaptopFromConsole(StoreInventory inventory, Scanner myObj) {
        String productName = readString(myObj, "Enter Name for laptop: ");

        double productPrice = readDouble(myObj, "Enter Price (1-10000): ", 1, 10000);

        int productId = readInt(myObj, "Enter Id (100-1000): ", 100, 1000);

        int RAMCount = readInt(myObj, "Enter count of RAM (0-128): ", 1, 128);

        return inventory.addProduct(new Laptop(productName, productPrice, productId, RAMCount));
    }

    public static boolean addHeadphonesFromConsole(StoreInventory inventory, Scanner myObj) {
        String productName = readString(myObj, "Enter Name for headphones: ");

        double productPrice = readDouble(myObj, "Enter Price (1-10000): ", 1, 10000);

        int productId = readInt(myObj, "Enter Id (100-1000): ", 100, 1000);

        boolean isWireless = readBoolean(myObj, "Enter is wireless (true/false)");

        return inventory.addProduct(new Headphones(productName, productPrice, productId, isWireless));
    }

    public static int readInt(Scanner myObj, String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            String input = myObj.nextLine().strip();

            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.printf("Number has to be between from %d to %d\n", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Wrong : Enter an integer in the 'int' range");
            }
        }
    }

    public static double readDouble(Scanner myObj, String prompt, double min, double max) {
        while (true) {
            System.out.println(prompt);
            String input = myObj.nextLine().strip();
            try {
                double price = Double.parseDouble(input);
                if (price > min && price <= max) {
                    return price;
                } else {
                    System.out.printf("Price has to be between %.2f and %.2f\n", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Price, decimal part separated by a dot");
            }
        }
    }

    public static boolean readBoolean(Scanner myObj, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = myObj.nextLine().strip();

            if (input.equalsIgnoreCase("true")) {
                return true;
            } else if (input.equalsIgnoreCase("false")) {
                return false;
            } else {
                System.out.println("Wrong : True or False only!");
            }
        }
    }

    public static String readString(Scanner myObj, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = myObj.nextLine();
            input = input.strip();
            if (input.isBlank()) {
                System.out.println("Wrong : name cant be null!");
            } else {
                return input;
            }
        }
    }

    public static void findProductFromConsole(Scanner myObj, StoreInventory inventory) {
        int input = readInt(myObj, "Enter ID: ", 100, 1000);
        Product product = inventory.getProductById(input);
        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product not found");
        }
    }

    public static void removeProductFromConsole(Scanner myObj, StoreInventory inventory) {
        int input = readInt(myObj, "Enter Id : ", 100, 1000);
        if (inventory.removeProduct(input)) {
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    public static void searchProductFromConsole(Scanner myObj, StoreInventory inventory) {
        String input = readString(myObj, "Enter name or ID : ");
        List<Product> result = new ArrayList<>();
        try {
            int id = Integer.parseInt(input);
            Product product = inventory.getProductById(id);
            if (product != null) {
                result.add(product);
            } else {
                result = inventory.findProductsByName(input);
            }
        } catch (NumberFormatException e) {
            result = inventory.findProductsByName(input);
        }
        if (result.isEmpty()) {
            System.out.println("Product not found");
        } else {
            for (Product p : result) {
                System.out.println(p);
            }
        }
    }

    public static void addToCartFromConsole(Scanner myObj, StoreInventory inventory, Cart cart) {
        int input = readInt(myObj, "Enter Id : ", 100, 1000);
        Product product = inventory.getProductById(input);
        if (product == null) {
            System.out.println("Product not found");
            return;
        } else {
            cart.addProduct(product);
            System.out.println("Product added");
        }
    }

    public static void searchCartFromConsole(Scanner myObj, Cart cart) {
        String input = readString(myObj, "Enter name or ID : ");
        List<Product> result = cart.searchProducts(input);
        if (result.isEmpty()) {
            System.out.println("Product not found");
        } else {
            for (Product p : result) {
                System.out.println(p);
            }
        }
    }

    public static void showCart(Cart cart) {
        if (cart.getProducts().isEmpty()) {
            System.out.println("Cart is empty");
        } else {
            for (Product p : cart.getProducts()) {
                System.out.println(p);
            }
            System.out.println("Total : " + cart.calculateTotal());
        }
    }

    public static void removeCartFromConsole(Scanner myObj, Cart cart) {
        int input = readInt(myObj, "Enter Id : ", 100, 1000);
        if (cart.removeProduct(input)) {
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    public static void filterCartByTypeFromConsole(Scanner myObj, Cart cart) {
        List<Product> result = new ArrayList<>();
        String type = readString(myObj, "Enter Type : (Phone, Laptop, Headphones) ");
        while (!type.equalsIgnoreCase("Phone")
                && !type.equalsIgnoreCase("Laptop")
                && !type.equalsIgnoreCase("Headphones")) {
            type = readString(myObj, "Enter Type : ");
        }
        result = cart.filterByType(type);
        if (result.isEmpty()) {
            System.out.println("Cart is empty");
        } else {
            for (Product p : result) {
                System.out.println(p);
            }
        }

    }
}
