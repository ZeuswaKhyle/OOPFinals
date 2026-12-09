public abstract class User {

    private int userId;
    private String userName;

    public User() {
        userId = 0;
        userName = "No name yet";
    }

    public User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    // Setter methods.
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    // Getter methods.
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    // Abstract method because both Customer and Staff has different menus.
    // Additionally, abstract method is used to make sure that the concrete class
    // implements it. For example, the Customer and Employee has different version
    // of the method.
    public abstract void displayMenu();

}
