public class FoodItem {

    // Stores data.
    private int foodId;
    private String foodName;
    private double price;
    private int stock;
    private int storageStock = 100;
    private String category;

    // Constructor.
    // 5 parameters
    public FoodItem(int foodId, String foodName, double price, int stock, String category) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Setter methods.
    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // ===============

    // Getter methods.
    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getStorageStock() {
        return storageStock;
    }

    public String getCategory() {
        return category;
    }

    // Checks the quantity and transfers the stock from storage to available stock.
    public boolean addStock(int quantity) {
        if (quantity > 0 && quantity <= 100 && quantity <= storageStock) {
            stock += quantity;
            storageStock -= quantity;
            return true;
        }

        return false;
    }

    // Reduce stock when there is a confirmed order.
    // Returns true if the quantity is valid and enough stock is available.
    public boolean reduceStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            return true;
        }

        return false;
    }

    // Checks if the item has available stock for the requested quantity.
    public boolean hasEnoughStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            return true;
        }

        return false;
    }

}
