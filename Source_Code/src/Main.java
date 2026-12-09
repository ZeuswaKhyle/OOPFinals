import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<FoodItem> foodItems = new ArrayList<>();

        // Stores all confirmed customer orders.
        ArrayList<Order> orders = new ArrayList<>();
        int nextOrderId = 1;

        Scanner sc = new Scanner(System.in);

        // Default Food items
        // 1st argument = FoodId, 2nd = Food Name, 3rd = Price, Fourth = Stock, Last =
        // Category
        foodItems.add(new FoodItem(1, "Diwata Chicken", 120, 15, "Main Dish"));
        foodItems.add(new FoodItem(2, "Crispy Pork Sisig ", 99, 10, "Main Dish"));
        foodItems.add(new FoodItem(3, "Sizzling Liempo", 105, 5, "Main Dish"));

        foodItems.add(new FoodItem(4, "Iced Tea", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(5, "Coke", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(6, "Gulaman", 20, 15, "Drinks"));

        foodItems.add(new FoodItem(7, "Sinigang", 130, 3, "Soup"));
        foodItems.add(new FoodItem(8, "Bulalo", 150, 3, "Soup"));
        foodItems.add(new FoodItem(9, "Nilaga", 160, 3, "Soup"));

        boolean isRunning = true;

        System.out.println("===== WELCOME TO CONCHING'S ORDERING SYSTEM =====");

        while (isRunning) {

            System.out.println("===== MAIN MENU =====");
            System.out.println("[1] Customer");
            System.out.println("[2] Staff");
            System.out.println("[3] Exit");

            System.out.print("Enter your choice: ");
            String input = sc.nextLine();

            if (!input.matches("[1-3]")) {
                System.out.println("Invalid input. Please enter a number from 1 to 3.");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter your name: ");
                    String customerName = sc.nextLine();

                    Customer customer = new Customer(0, customerName);
                    boolean isCustomerMenuRunning = true;

                    while (isCustomerMenuRunning) {

                        customer.displayMenu();

                        System.out.print("Enter your choice: ");
                        String customerInput = sc.nextLine();

                        if (!customerInput.matches("[1-5]")) {
                            System.out.println("Invalid input. Please enter a number from 1 to 5.");
                            continue;
                        }

                        int customerChoice = Integer.parseInt(customerInput);

                        switch (customerChoice) {
                            case 1 -> {
                                boolean isSelectingFood = true;
                                boolean isReturningToCustomerMenu = false;
                                while (isSelectingFood) {
                                    customer.displayFoodMenu(foodItems);

                                    System.out.print("Enter food number (0 to return): ");
                                    String foodInput = sc.nextLine();
                                    int foodNumberChoice;

                                    if (!foodInput.matches("0|[1-9][0-9]*")) {
                                        System.out.println("Invalid input. Please enter a valid food number.");
                                        continue;
                                    }

                                    try {
                                        foodNumberChoice = Integer.parseInt(foodInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid input. Number is too large.");
                                        continue;
                                    }

                                    if (foodNumberChoice == 0) {
                                        isSelectingFood = false;
                                        isReturningToCustomerMenu = true;
                                        continue;
                                    }

                                    if (foodNumberChoice < 1 || foodNumberChoice > foodItems.size()) {
                                        System.out.println(
                                                "Invalid food number. Please select a valid food number from the menu.");
                                        continue;
                                    }

                                    FoodItem selectedFood = customer.getFoodByNumber(foodItems, foodNumberChoice);
                                    System.out.println("Selected Food: " + selectedFood.getFoodName());
                                    System.out.println("Price: PHP" + selectedFood.getPrice());
                                    System.out.println("Available Stock: " + customer.getAvailableStock(selectedFood));

                                    if (!customer.checkFoodStock(selectedFood, 1)) {
                                        System.out.println("Sorry, this food is currently out of stock.");
                                        continue;
                                    }

                                    int quantityChoice = 0;

                                    boolean isValidQuantity = false;

                                    while (!isValidQuantity) {
                                        System.out.print("Enter quantity: ");
                                        String quantityInput = sc.nextLine();

                                        if (!quantityInput.matches("[1-9][0-9]*")) {
                                            System.out.println("Invalid input. Please enter a valid quantity.");
                                            continue;
                                        }

                                        try {
                                            quantityChoice = Integer.parseInt(quantityInput);
                                        } catch (NumberFormatException e) {
                                            System.out.println("Invalid input. Number is too large.");
                                            continue;
                                        }

                                        if (!customer.isValidQuantity(quantityChoice)) {
                                            System.out.println("Quantity must be greater than 0.");
                                            continue;
                                        }

                                        if (!customer.checkFoodStock(selectedFood, quantityChoice)) {
                                            System.out.println(
                                                    "Insufficient stock. Available stock: "
                                                            + customer.getAvailableStock(selectedFood));
                                            continue;
                                        }
                                        isValidQuantity = true;

                                    }

                                    customer.addToCart(selectedFood, quantityChoice);
                                    System.out.println("Food added to cart successfully!");

                                    System.out.print("Would you like to order another food? (Yes/No): ");

                                    boolean isValidChoice = false;

                                    while (!isValidChoice) {
                                        String anotherFoodChoice = sc.nextLine();

                                        if (anotherFoodChoice.equalsIgnoreCase("No")) {
                                            isSelectingFood = false;
                                            isValidChoice = true;
                                        } else if (anotherFoodChoice.equalsIgnoreCase("Yes")) {
                                            isValidChoice = true;
                                            System.out.println("Select another food item.");
                                        } else {
                                            System.out.println("Invalid input. Please enter Yes or No.");
                                            System.out.print("Would you like to order another food? (Yes/No): ");

                                        }
                                    }

                                }

                                if (isReturningToCustomerMenu) {
                                    continue;
                                }

                                customer.displayCartSummary();
                                System.out.print("Do you want to confirm your order? (Yes/No): ");

                                boolean isValidOrderConfirmation = false;
                                while (!isValidOrderConfirmation) {
                                    String orderConfirmation = sc.nextLine();

                                    if (orderConfirmation.equalsIgnoreCase("No")) {
                                        System.out.println("Order cancelled.");
                                        customer.clearFoodCart();
                                        isValidOrderConfirmation = true;
                                    } else if (orderConfirmation.equalsIgnoreCase("Yes")) {
                                        System.out.println("Order confirmed!");
                                        double totalAmount = customer.calculateTotal();

                                        Order newOrder = new Order(nextOrderId, customer, customer.getFoodCart(),
                                                customer.getFoodQuantities(), totalAmount);

                                        orders.add(newOrder);

                                        for (int i = 0; i < newOrder.getOrderedItems().size(); i++) {
                                            FoodItem item = newOrder.getOrderedItems().get(i);
                                            int quantity = newOrder.getOrderedQuantities().get(i);

                                            item.reduceStock(quantity);
                                        }

                                        nextOrderId++;
                                        customer.clearFoodCart();

                                        System.out.println("===== ORDER RECEIPT =====");
                                        newOrder.displayOrderDetails();
                                        newOrder.displayOrderStatus();

                                        isValidOrderConfirmation = true;
                                    } else {
                                        System.out.println("Invalid input. Please enter Yes or No");
                                        System.out.print("Do you want to confirm your order? (Yes/No): ");
                                    }

                                }

                            }

                            case 2 -> {
                                System.out.println("===== VIEW CART =====");

                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is empty.");
                                } else {
                                    customer.displayCartSummary();
                                }
                            }

                            case 3 -> {
                                System.out.println("===== REMOVE ITEM FROM CART =====");

                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is empty.");
                                    continue;
                                }

                                customer.displayCartForRemoval();

                                while (true) {
                                    System.out.print("Enter cart item number to remove: ");

                                    String removeInput = sc.nextLine();

                                    if (!removeInput.matches("[1-9][0-9]*")) {
                                        System.out.println("Invalid input. Please enter a valid cart number.");
                                        continue;
                                    }

                                    int cartNumber;

                                    try {
                                        cartNumber = Integer.parseInt(removeInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid input. Number is too large.");
                                        continue;
                                    }

                                    if (customer.removeFromCart(cartNumber)) {
                                        System.out.println("Item removed from cart successfully!");
                                        break;
                                    } else {
                                        System.out.println("Invalid cart number. Please select an existing item.");
                                    }
                                }
                            }

                            case 4 -> {
                                if (customer.getFoodCart().isEmpty()) {
                                    System.out.println("Your cart is already empty.");
                                    continue;
                                }

                                System.out.print("Are you sure you want to clear your cart? (Yes/No): ");
                                String clearCartChoice = sc.nextLine();

                                if (clearCartChoice.equalsIgnoreCase("Yes")) {
                                    customer.clearFoodCart();
                                    System.out.println("Cart cleared successfully!");
                                } else if (clearCartChoice.equalsIgnoreCase("No")) {
                                    System.out.println("Clear cart cancelled.");
                                } else {
                                    System.out.println("Invalid input. Cart was not cleared.");
                                }
                            }

                            case 5 -> {
                                isCustomerMenuRunning = false;
                            }

                            default -> System.out.println("Invalid choice. Please enter a number from 1 to 5.");

                        }
                    }
                }
                case 2 -> {
                    Staff staff = new Staff(001, "Admin");
                    boolean isStaffMenuRunning = true;

                    while (isStaffMenuRunning) {
                        staff.displayMenu();

                        System.out.print("Enter your choice: ");
                        String staffInput = sc.nextLine();

                        if (!staffInput.matches("[1-4]")) {
                            System.out.println("Invalid input. Please enter a number from 1 to 4.");
                            continue;
                        }

                        int staffChoice = Integer.parseInt(staffInput);

                        switch (staffChoice) {
                            case 1 -> {
                                // Pending Orders
                                staff.displayPendingOrders(orders);
                            }
                            case 2 -> {
                                // All Orders
                                staff.displayAllOrders(orders);
                            }
                            case 3 -> {
                                // Manage Stock
                                staff.manageFoodStock(foodItems, sc);
                            }
                            case 4 -> {
                                isStaffMenuRunning = false;
                                System.out.println("Staff logged out.");
                            }
                        }
                    }

                }
                case 3 -> {
                    System.out.println("Exiting the system.");
                    isRunning = false;
                }
                default -> System.out.println("Invalid choice. Please enter a valid choice.");
            }
        }

    }
}
