import java.util.ArrayList;
import java.util.Scanner;

// Staff is a type of User, so it uses "extends User".
// Staff handles orders and food stock. It does NOT own any lists.
// The shared lists from Main are given to each method as parameters.
public class Staff extends User {

    // Constructor: creates a staff member with an ID and a name.
    // super(...) sends the ID and name to the User constructor.
    public Staff(String userName) {
        super(userName);
    }

    // Displays the staff menu.
    // @Override means we replace the abstract displayMenu() from User.
    @Override
    public void displayMenu() {
        System.out.println("========================================");
        System.out.println("         ===== STAFF MENU =====");
        System.out.println("========================================");
        System.out.println("[1] Pending Orders");
        System.out.println("[2] All Orders");
        System.out.println("[3] Manage Stock");
        System.out.println("[4] Update Order Status");
        System.out.println("[5] Logout");
    }

    // Displays only the orders that have the status "Pending".
    // The orders list is the shared list from Main.
    public void displayPendingOrders(ArrayList<Order> orders) {

        System.out.println("========================================");
        System.out.println("       ===== PENDING ORDERS =====");
        System.out.println("========================================");

        // This variable remembers if we found at least one pending order.
        boolean foundPending = false;

        for (Order order : orders) {
            // equals() compares text. We use it instead of ==.
            if (order.getOrderStatus().equals("Pending")) {
                order.displayOrderDetails();
                order.displayOrderStatus();
                System.out.println();
                foundPending = true;
            }
        }

        // If no pending order was found, tell the staff.
        if (!foundPending) {
            System.out.println("There are no pending orders.");
            System.out.println();
        }
    }

    // Displays every order, no matter what the status is.
    public void displayAllOrders(ArrayList<Order> orders) {
        System.out.println("========================================");
        System.out.println("       ===== ALL ORDERS =====");
        System.out.println("========================================");

        if (orders.isEmpty()) {
            System.out.println("There are no orders yet.");
            System.out.println();
            return; // Stop the method here.
        }

        for (Order order : orders) {
            order.displayOrderDetails();
            order.displayOrderStatus();
            System.out.println();
        }
    }

    // Moves one selected order to the next status.
    // Sequence: Pending -> Preparing -> Ready -> Completed
    // The Scanner is created in Main and given to this method.
    public void updateOrderStatus(ArrayList<Order> orders, Scanner sc) {

        if (orders.isEmpty()) {
            System.out.println("There are no orders to update.");
            return;
        }

        // Show the orders first so the staff can see the Order IDs.
        displayAllOrders(orders);

        int orderId = 0;
        Order selectedOrder = null;

        while (selectedOrder == null) {

            System.out.print("Enter the Order ID to update (0 to cancel): ");
            String text = sc.nextLine();

            // try-catch stops the program from crashing if the staff types letters.
            try {
                orderId = Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (orderId == 0) {
                System.out.println("Order status update cancelled.");
                return;
            }

            if (orderId < 0) {
                System.out.println("Invalid Order ID. Please try again.");
                continue;
            }

            for (Order order : orders) {
                if (order.getOrderId() == orderId) {
                    selectedOrder = order;
                    break;
                }
            }

            if (selectedOrder == null) {
                System.out.println("Order not found. Please try again.");
            }
        }

        // Find the next status from the current status.
        String currentStatus = selectedOrder.getOrderStatus();
        String nextStatus;

        if (currentStatus.equals("Pending")) {
            nextStatus = "Preparing";
        } else if (currentStatus.equals("Preparing")) {
            nextStatus = "Ready";
        } else if (currentStatus.equals("Ready")) {
            nextStatus = "Completed";
        } else {
            System.out.println("This order is already Completed.");
            return;
        }

        // setOrderStatus() returns true if the change worked.
        if (selectedOrder.setOrderStatus(nextStatus)) {
            System.out.println("Order " + orderId + " is now " + nextStatus + ".");
        } else {
            System.out.println("The status could not be changed.");
        }
    }

    // Displays each food name and its available stock.
    // The number before each food is used when staff selects a food.
    public void displayFoodStock(ArrayList<FoodItem> foodItems) {
        System.out.println("========================================");
        System.out.println("     ===== MANAGE FOOD STOCK =====");
        System.out.println("========================================");

        for (int i = 0; i < foodItems.size(); i++) {
            FoodItem item = foodItems.get(i);
            // i starts at 0, so we show i + 1 to start the list at 1.
            System.out.println((i + 1) + ". " + item.getFoodName()
                    + " - Stock: " + item.getStock());
        }
    }

    // Lets staff choose a food item and add stock to it.
    // Only quantities from 1 to 1000 are accepted.
    public void manageFoodStock(ArrayList<FoodItem> foodItems, Scanner sc) {

        displayFoodStock(foodItems);

        int foodNumber;

        while (true) {
            System.out.println("========================================");
            System.out.println("Select a food item to add stock.");
            System.out.print("Select a food number (0 to cancel): ");
            String foodText = sc.nextLine();

            try {
                foodNumber = Integer.parseInt(foodText.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid food number.");
                continue;
            }

            if (foodNumber == 0) {
                System.out.println("Stock management cancelled.");
                return;
            }

            // The number must be inside the list size.
            if (foodNumber < 1 || foodNumber > foodItems.size()) {
                System.out.println("Food number not found. Please try again.");
                continue;
            }

            break;

        }
        // Lists start at index 0, so we subtract 1.
        // This is the SAME FoodItem object that customers see.
        FoodItem selectedFood = foodItems.get(foodNumber - 1);

        int quantity;

        while (true) {
            System.out.print("Enter quantity to add (1-1000, 0 to cancel): ");
            String quantityText = sc.nextLine();

            try {
                quantity = Integer.parseInt(quantityText.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (quantity == 0) {
                System.out.println("Stock update cancelled.");
                return;
            }

            // Check the allowed range.
            if (quantity < 1 || quantity > 1000) {
                System.out.println("Quantity must be from 1 to 1000.");
                continue;
            }

            break;

        }

        System.out.print("Are you sure you want to add " + quantity + " stock to " + selectedFood.getFoodName()
                + "? (Yes/No): ");

        String confirmation = sc.nextLine();

        if (!confirmation.equalsIgnoreCase("Yes")) {
            System.out.println("Stock update cancelled.");
            return;
        }

        // addStock() changes the shared FoodItem object.
        if (selectedFood.addStock(quantity)) {
            System.out.println("Added " + quantity + " to " + selectedFood.getFoodName()
                    + ". New stock: " + selectedFood.getStock());
        } else {
            System.out.println("Stock could not be added.");
        }
    }
}